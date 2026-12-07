package ma.bankpoc.transfer.query.handler;

import ma.bankpoc.transfer.query.model.TransferEntity;
import ma.bankpoc.transfer.query.queries.AllTransfers;
import ma.bankpoc.transfer.query.queries.TransferById;
import ma.bankpoc.transfer.query.queries.TransfersByBeneficiary;
import ma.bankpoc.transfer.query.queries.TransfersByPeriod;
import ma.bankpoc.transfer.query.queries.TransfersByStatus;
import ma.bankpoc.transfer.query.queries.TransfersByType;
import ma.bankpoc.transfer.query.queries.TransfersResponse;
import ma.bankpoc.transfer.query.repository.TransferRepository;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;

@Component
public class TransferQueryHandler {
    private final TransferRepository repository;
    public TransferQueryHandler(TransferRepository repository) { this.repository = repository; }

    @QueryHandler
    public TransfersResponse handle(AllTransfers query) {
        return new TransfersResponse(repository.findAll());
    }
    @QueryHandler
    public TransferEntity handle(TransferById query) {
        return repository.findById(query.getId()).orElse(null);
    }
    @QueryHandler
    public TransfersResponse handle(TransfersByBeneficiary query) {
        return new TransfersResponse(repository.findAllByBeneficiaryId(query.getBeneficiaryId()));
    }
    @QueryHandler
    public TransfersResponse handle(TransfersByStatus query) {
        return new TransfersResponse(repository.findAllByStatus(query.getStatus()));
    }
    @QueryHandler
    public TransfersResponse handle(TransfersByType query) {
        return new TransfersResponse(repository.findAllByTransferType(query.getTransferType()));
    }
    @QueryHandler
    public TransfersResponse handle(TransfersByPeriod query) {
        return new TransfersResponse(repository.findAllByDateBetween(query.getStart(), query.getEnd()));
    }
}
