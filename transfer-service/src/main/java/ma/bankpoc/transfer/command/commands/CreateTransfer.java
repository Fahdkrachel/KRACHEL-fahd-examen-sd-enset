package ma.bankpoc.transfer.command.commands;

import ma.bankpoc.transfer.domain.TransferType;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class CreateTransfer {
    private String id;
    private String beneficiaryId;
    private String debitAccountRib;
    private BigDecimal amount;
    private String description;
    private LocalDateTime date;
    private TransferType transferType;

    public CreateTransfer() { }

    public CreateTransfer(String id, String beneficiaryId, String debitAccountRib, BigDecimal amount,
                          String description, LocalDateTime date, TransferType transferType) {
        this.id = id;
        this.beneficiaryId = beneficiaryId;
        this.debitAccountRib = debitAccountRib;
        this.amount = amount;
        this.description = description;
        this.date = date;
        this.transferType = transferType;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getBeneficiaryId() { return beneficiaryId; }
    public void setBeneficiaryId(String beneficiaryId) { this.beneficiaryId = beneficiaryId; }
    public String getDebitAccountRib() { return debitAccountRib; }
    public void setDebitAccountRib(String debitAccountRib) { this.debitAccountRib = debitAccountRib; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public LocalDateTime getDate() { return date; }
    public void setDate(LocalDateTime date) { this.date = date; }
    public TransferType getTransferType() { return transferType; }
    public void setTransferType(TransferType transferType) { this.transferType = transferType; }
}
