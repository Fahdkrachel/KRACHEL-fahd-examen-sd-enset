package ma.bankpoc.transfer.query.handler;

import ma.bankpoc.transfer.command.events.TransferCanceled;
import ma.bankpoc.transfer.command.events.TransferCreated;
import ma.bankpoc.transfer.command.events.TransferExecuted;
import ma.bankpoc.transfer.command.events.TransferRejected;
import ma.bankpoc.transfer.domain.TransferStatus;
import ma.bankpoc.transfer.query.model.TransferEntity;
import ma.bankpoc.transfer.query.repository.TransferRepository;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class TransferProjection {
    private final TransferRepository repository;

    public TransferProjection(TransferRepository repository) {
        this.repository = repository;
    }

    @EventHandler
    @Transactional
    public void on(TransferCreated event) {
        repository.save(new TransferEntity(event.getId(), event.getBeneficiaryId(), event.getDebitAccountRib(),
                event.getAmount(), event.getDescription(), event.getDate(), event.getTransferType(),
                TransferStatus.PENDING));
    }

    @EventHandler
    @Transactional
    public void on(TransferExecuted event) {
        repository.findById(event.getId()).ifPresent(t -> t.setStatus(TransferStatus.EXECUTED));
    }

    @EventHandler
    @Transactional
    public void on(TransferRejected event) {
        repository.findById(event.getId()).ifPresent(t -> {
            t.setStatus(TransferStatus.REJECTED);
            t.setRejectionReason(event.getReason());
        });
    }

    @EventHandler
    @Transactional
    public void on(TransferCanceled event) {
        repository.findById(event.getId()).ifPresent(t -> t.setStatus(TransferStatus.CANCELED));
    }
}
