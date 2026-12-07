package ma.bankpoc.beneficiary.command.events;

import java.util.Objects;

public class BeneficiaireSupprime {
    private String id;

    public BeneficiaireSupprime() {
    }

    public BeneficiaireSupprime(String id) {
        this.id = id;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    @Override
    public boolean equals(Object other) {
        return this == other || other instanceof BeneficiaireSupprime that && Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
