package ma.bankpoc.transfer.query.mcp;

import ma.bankpoc.transfer.domain.TransferStatus;
import ma.bankpoc.transfer.query.model.TransferEntity;
import ma.bankpoc.transfer.query.queries.TransfersByBeneficiary;
import ma.bankpoc.transfer.query.queries.TransfersByPeriod;
import ma.bankpoc.transfer.query.queries.TransfersByStatus;
import ma.bankpoc.transfer.query.queries.TransfersResponse;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springaicommunity.mcp.annotation.McpTool;
import org.springaicommunity.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Component
public class TransferMcpTools {
    private final QueryGateway queryGateway;

    public TransferMcpTools(QueryGateway queryGateway) {
        this.queryGateway = queryGateway;
    }

    @McpTool(name = "lister_virements_par_statut", description = "Liste les virements correspondant à un statut.",
            annotations = @McpTool.McpAnnotations(readOnlyHint = true, destructiveHint = false, idempotentHint = true))
    public List<TransferEntity> listerParStatut(
            @McpToolParam(description = "Statut : PENDING, EXECUTED, REJECTED ou CANCELED", required = true)
            TransferStatus status) {
        return liste(new TransfersByStatus(status));
    }

    @McpTool(name = "lister_virements_par_beneficiaire", description = "Liste les virements d'un bénéficiaire.",
            annotations = @McpTool.McpAnnotations(readOnlyHint = true, destructiveHint = false, idempotentHint = true))
    public List<TransferEntity> listerParBeneficiaire(
            @McpToolParam(description = "Identifiant exact du bénéficiaire", required = true) String beneficiaryId) {
        return liste(new TransfersByBeneficiary(beneficiaryId));
    }

    @McpTool(name = "lister_virements_par_periode", description = "Liste les virements créés entre deux dates incluses. Format attendu : yyyy-MM-ddTHH:mm:ss.",
            annotations = @McpTool.McpAnnotations(readOnlyHint = true, destructiveHint = false, idempotentHint = true))
    public List<TransferEntity> listerParPeriode(
            @McpToolParam(description = "Début de période, format yyyy-MM-ddTHH:mm:ss", required = true) String debut,
            @McpToolParam(description = "Fin de période, format yyyy-MM-ddTHH:mm:ss", required = true) String fin) {
        LocalDateTime start = LocalDateTime.parse(debut);
        LocalDateTime end = LocalDateTime.parse(fin);
        if (start.isAfter(end)) {
            throw new IllegalArgumentException("La date de début doit précéder ou égaler la date de fin.");
        }
        return liste(new TransfersByPeriod(start, end));
    }

    @McpTool(name = "resumer_virements_par_statut", description = "Compte le nombre de virements pour chaque statut.",
            annotations = @McpTool.McpAnnotations(readOnlyHint = true, destructiveHint = false, idempotentHint = true))
    public Map<String, Long> resumerParStatut() {
        Map<String, Long> resume = new LinkedHashMap<>();
        for (TransferStatus status : TransferStatus.values()) {
            resume.put(status.name(), (long) liste(new TransfersByStatus(status)).size());
        }
        return resume;
    }

    private List<TransferEntity> liste(Object query) {
        return queryGateway.query(query, ResponseTypes.instanceOf(TransfersResponse.class)).join().getTransfers();
    }
}
