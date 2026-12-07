package ma.bankpoc.beneficiary.query.queries;

public class BeneficiaireParRib {
    private String rib;

    public BeneficiaireParRib() {
    }

    public BeneficiaireParRib(String rib) {
        this.rib = rib;
    }

    public String getRib() { return rib; }
    public void setRib(String rib) { this.rib = rib; }
}
