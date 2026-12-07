package ma.bankpoc.transfer.command.web;

import io.swagger.v3.oas.annotations.media.Schema;
import ma.bankpoc.transfer.domain.TransferType;

import java.math.BigDecimal;

@Schema(description = "Informations nécessaires à la création d'un virement")
public class TransferRequest {
    @Schema(description = "Identifiant du bénéficiaire existant", example = "a1b2c3d4-e5f6-4789-8123-456789abcdef")
    private String beneficiaryId;
    @Schema(description = "RIB du compte à débiter", example = "123456789012345678901236")
    private String debitAccountRib;
    @Schema(description = "Montant en DH, strictement supérieur à 100", example = "250.00")
    private BigDecimal amount;
    @Schema(description = "Motif du virement", example = "Facture électricité")
    private String description;
    @Schema(description = "Type du virement", example = "NORMAL")
    private TransferType transferType;

    public TransferRequest() { }
    public String getBeneficiaryId() { return beneficiaryId; }
    public void setBeneficiaryId(String beneficiaryId) { this.beneficiaryId = beneficiaryId; }
    public String getDebitAccountRib() { return debitAccountRib; }
    public void setDebitAccountRib(String debitAccountRib) { this.debitAccountRib = debitAccountRib; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public TransferType getTransferType() { return transferType; }
    public void setTransferType(TransferType transferType) { this.transferType = transferType; }
}
