package ma.bankpoc.beneficiary.query.queries;

import ma.bankpoc.beneficiary.query.model.BeneficiaireEntity;

import java.util.ArrayList;
import java.util.List;

/** Enveloppe sérialisable utilisée pour transporter une liste via Axon Server. */
public class BeneficiairesResponse {
    private List<BeneficiaireEntity> beneficiaires = new ArrayList<>();

    public BeneficiairesResponse() {
    }

    public BeneficiairesResponse(List<BeneficiaireEntity> beneficiaires) {
        this.beneficiaires = beneficiaires;
    }

    public List<BeneficiaireEntity> getBeneficiaires() {
        return beneficiaires;
    }

    public void setBeneficiaires(List<BeneficiaireEntity> beneficiaires) {
        this.beneficiaires = beneficiaires;
    }
}
