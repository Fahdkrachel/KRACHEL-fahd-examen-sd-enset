package ma.bankpoc.beneficiary.query.mcp;

import ma.bankpoc.beneficiary.domain.TypePersonne;
import ma.bankpoc.beneficiary.query.model.BeneficiaireEntity;
import ma.bankpoc.beneficiary.query.queries.BeneficiaireParId;
import ma.bankpoc.beneficiary.query.queries.BeneficiaireParRib;
import ma.bankpoc.beneficiary.query.queries.BeneficiairesParTypePersonne;
import ma.bankpoc.beneficiary.query.queries.BeneficiairesResponse;
import ma.bankpoc.beneficiary.query.queries.TousLesBeneficiaires;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springaicommunity.mcp.annotation.McpTool;
import org.springaicommunity.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class BeneficiaireMcpTools {
    private final QueryGateway queryGateway;

    public BeneficiaireMcpTools(QueryGateway queryGateway) {
        this.queryGateway = queryGateway;
    }

    @McpTool(name = "lister_beneficiaires", description = "Liste les bénéficiaires enregistrés.",
            annotations = @McpTool.McpAnnotations(readOnlyHint = true, destructiveHint = false, idempotentHint = true))
    public List<BeneficiaireEntity> listerBeneficiaires() {
        return queryGateway.query(new TousLesBeneficiaires(), ResponseTypes.instanceOf(BeneficiairesResponse.class))
                .join().getBeneficiaires();
    }

    @McpTool(name = "rechercher_beneficiaire_par_id", description = "Recherche un bénéficiaire à partir de son identifiant.",
            annotations = @McpTool.McpAnnotations(readOnlyHint = true, destructiveHint = false, idempotentHint = true))
    public BeneficiaireEntity rechercherParId(
            @McpToolParam(description = "Identifiant exact du bénéficiaire", required = true) String id) {
        return queryGateway.query(new BeneficiaireParId(id), BeneficiaireEntity.class).join();
    }

    @McpTool(name = "consulter_beneficiaire_par_rib", description = "Consulte le bénéficiaire associé à un RIB.",
            annotations = @McpTool.McpAnnotations(readOnlyHint = true, destructiveHint = false, idempotentHint = true))
    public BeneficiaireEntity consulterParRib(
            @McpToolParam(description = "RIB exact du bénéficiaire", required = true) String rib) {
        return queryGateway.query(new BeneficiaireParRib(rib), BeneficiaireEntity.class).join();
    }

    @McpTool(name = "lister_beneficiaires_par_type", description = "Liste les bénéficiaires d'un type de personne.",
            annotations = @McpTool.McpAnnotations(readOnlyHint = true, destructiveHint = false, idempotentHint = true))
    public List<BeneficiaireEntity> listerParType(
            @McpToolParam(description = "Type de personne : PHYSIQUE ou MORALE", required = true) TypePersonne type) {
        return queryGateway.query(new BeneficiairesParTypePersonne(type),
                ResponseTypes.instanceOf(BeneficiairesResponse.class)).join().getBeneficiaires();
    }
}
