package ma.bankpoc.beneficiary.command.web;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Identifiant attribué au bénéficiaire créé")
public class BeneficiaireCreeResponse {
    @Schema(example = "2ce89df7-0be4-44af-8c04-8e96e25c55f6")
    private String id;

    public BeneficiaireCreeResponse() {
    }

    public BeneficiaireCreeResponse(String id) {
        this.id = id;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
}
