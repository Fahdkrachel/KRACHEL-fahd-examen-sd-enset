package ma.bankpoc.transfer.query.queries;

public class TransfersByBeneficiary {
    private String beneficiaryId;
    public TransfersByBeneficiary() { }
    public TransfersByBeneficiary(String beneficiaryId) { this.beneficiaryId = beneficiaryId; }
    public String getBeneficiaryId() { return beneficiaryId; }
    public void setBeneficiaryId(String beneficiaryId) { this.beneficiaryId = beneficiaryId; }
}
