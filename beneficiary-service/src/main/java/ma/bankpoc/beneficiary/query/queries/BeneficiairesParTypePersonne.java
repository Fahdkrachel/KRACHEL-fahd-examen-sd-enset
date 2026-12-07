package ma.bankpoc.beneficiary.query.queries;

import ma.bankpoc.beneficiary.domain.TypePersonne;

public class BeneficiairesParTypePersonne {
    private TypePersonne typePersonne;

    public BeneficiairesParTypePersonne() {
    }

    public BeneficiairesParTypePersonne(TypePersonne typePersonne) {
        this.typePersonne = typePersonne;
    }

    public TypePersonne getTypePersonne() { return typePersonne; }
    public void setTypePersonne(TypePersonne typePersonne) { this.typePersonne = typePersonne; }
}
