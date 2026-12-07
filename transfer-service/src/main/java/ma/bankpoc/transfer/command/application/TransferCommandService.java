package ma.bankpoc.transfer.command.application;

import ma.bankpoc.beneficiary.query.queries.BeneficiaireExiste;
import ma.bankpoc.transfer.command.commands.CancelTransfer;
import ma.bankpoc.transfer.command.commands.CreateTransfer;
import ma.bankpoc.transfer.command.commands.ExecuteTransfer;
import ma.bankpoc.transfer.command.commands.RejectTransfer;
import ma.bankpoc.transfer.command.exception.TransferBusinessException;
import ma.bankpoc.transfer.domain.TransferType;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class TransferCommandService {
    private final CommandGateway commandGateway;
    private final QueryGateway queryGateway;

    public TransferCommandService(CommandGateway commandGateway, QueryGateway queryGateway) {
        this.commandGateway = commandGateway;
        this.queryGateway = queryGateway;
    }

    public String create(String beneficiaryId, String debitAccountRib, BigDecimal amount,
                         String description, TransferType transferType) {
        Boolean exists = queryGateway.query(new BeneficiaireExiste(beneficiaryId),
                ResponseTypes.instanceOf(Boolean.class)).join();
        if (!Boolean.TRUE.equals(exists)) {
            throw new TransferBusinessException("Le bénéficiaire demandé n'existe pas.");
        }

        String id = UUID.randomUUID().toString();
        commandGateway.sendAndWait(new CreateTransfer(id, beneficiaryId, debitAccountRib, amount,
                description, LocalDateTime.now(), transferType));
        if (transferType == TransferType.INSTANT) {
            commandGateway.sendAndWait(new ExecuteTransfer(id));
        }
        return id;
    }

    public void execute(String id) {
        commandGateway.sendAndWait(new ExecuteTransfer(id));
    }

    public void reject(String id, String reason) {
        commandGateway.sendAndWait(new RejectTransfer(id, reason));
    }

    public void cancel(String id) {
        commandGateway.sendAndWait(new CancelTransfer(id));
    }
}
