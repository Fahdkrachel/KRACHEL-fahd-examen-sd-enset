package ma.bankpoc.transfer.command.aggregate;

import ma.bankpoc.transfer.command.commands.CancelTransfer;
import ma.bankpoc.transfer.command.commands.CreateTransfer;
import ma.bankpoc.transfer.command.commands.ExecuteTransfer;
import ma.bankpoc.transfer.command.commands.RejectTransfer;
import ma.bankpoc.transfer.command.events.TransferCanceled;
import ma.bankpoc.transfer.command.events.TransferCreated;
import ma.bankpoc.transfer.command.events.TransferExecuted;
import ma.bankpoc.transfer.command.events.TransferRejected;
import ma.bankpoc.transfer.command.exception.TransferBusinessException;
import ma.bankpoc.transfer.domain.TransferStatus;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

import java.math.BigDecimal;

@Aggregate
public class TransferAggregate {
    @AggregateIdentifier
    private String id;
    private TransferStatus status;

    protected TransferAggregate() {
        // Constructeur utilisé par Axon pour reconstruire l'agrégat depuis les événements.
    }

    @CommandHandler
    public TransferAggregate(CreateTransfer command) {
        if (command.getId() == null || command.getId().isBlank()) {
            throw new TransferBusinessException("L'identifiant du virement est obligatoire.");
        }
        if (command.getBeneficiaryId() == null || command.getBeneficiaryId().isBlank()) {
            throw new TransferBusinessException("L'identifiant du bénéficiaire est obligatoire.");
        }
        if (command.getAmount() == null || command.getAmount().compareTo(new BigDecimal("100")) <= 0) {
            throw new TransferBusinessException("Le montant du virement doit être strictement supérieur à 100 DH.");
        }
        if (command.getTransferType() == null) {
            throw new TransferBusinessException("Le type de virement est obligatoire.");
        }
        if (command.getDate() == null) {
            throw new TransferBusinessException("La date du virement est obligatoire.");
        }
        if (command.getDebitAccountRib() == null || command.getDebitAccountRib().isBlank()
                || soldeSimule(command.getDebitAccountRib()).compareTo(command.getAmount()) < 0) {
            throw new TransferBusinessException("Le solde du compte débité est insuffisant.");
        }
        AggregateLifecycle.apply(new TransferCreated(command.getId(), command.getBeneficiaryId(),
                command.getDebitAccountRib(), command.getAmount(), command.getDescription(), command.getDate(),
                command.getTransferType()));
    }

    @CommandHandler
    public void handle(ExecuteTransfer command) {
        verifierEnAttente();
        AggregateLifecycle.apply(new TransferExecuted(id));
    }

    @CommandHandler
    public void handle(RejectTransfer command) {
        verifierEnAttente();
        AggregateLifecycle.apply(new TransferRejected(id, command.getReason()));
    }

    @CommandHandler
    public void handle(CancelTransfer command) {
        verifierEnAttente();
        AggregateLifecycle.apply(new TransferCanceled(id));
    }

    @EventSourcingHandler
    public void on(TransferCreated event) {
        id = event.getId();
        status = TransferStatus.PENDING;
    }

    @EventSourcingHandler
    public void on(TransferExecuted event) {
        status = TransferStatus.EXECUTED;
    }

    @EventSourcingHandler
    public void on(TransferRejected event) {
        status = TransferStatus.REJECTED;
    }

    @EventSourcingHandler
    public void on(TransferCanceled event) {
        status = TransferStatus.CANCELED;
    }

    private void verifierEnAttente() {
        if (status != TransferStatus.PENDING) {
            throw new TransferBusinessException("Transition refusée : seul un virement PENDING peut changer d'état.");
        }
    }

    /** Solde fictif stable pour un RIB donné, compris entre 1 000 et 100 999 DH. */
    private BigDecimal soldeSimule(String rib) {
        long somme = 0;
        for (int i = 0; i < rib.length(); i++) {
            char chiffre = rib.charAt(i);
            if (!Character.isDigit(chiffre)) {
                return BigDecimal.ZERO;
            }
            somme += chiffre - '0';
        }
        return BigDecimal.valueOf(1_000 + (somme * 17) % 100_000);
    }
}
