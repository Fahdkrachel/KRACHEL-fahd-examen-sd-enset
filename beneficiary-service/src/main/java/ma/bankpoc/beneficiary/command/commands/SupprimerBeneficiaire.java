package ma.bankpoc.beneficiary.command.commands;

import org.axonframework.modelling.command.TargetAggregateIdentifier;

public class SupprimerBeneficiaire {
    @TargetAggregateIdentifier
    private String id;

    public SupprimerBeneficiaire() {
    }

    public SupprimerBeneficiaire(String id) {
        this.id = id;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
}
