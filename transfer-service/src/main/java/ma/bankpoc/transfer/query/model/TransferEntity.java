package ma.bankpoc.transfer.query.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import ma.bankpoc.transfer.domain.TransferStatus;
import ma.bankpoc.transfer.domain.TransferType;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "transfers")
public class TransferEntity {
    @Id
    private String id;
    @Column(nullable = false)
    private String beneficiaryId;
    @Column(nullable = false, length = 24)
    private String debitAccountRib;
    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal amount;
    private String description;
    @Column(nullable = false)
    private LocalDateTime date;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TransferType transferType;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TransferStatus status;
    private String rejectionReason;

    protected TransferEntity() { }

    public TransferEntity(String id, String beneficiaryId, String debitAccountRib, BigDecimal amount,
                          String description, LocalDateTime date, TransferType transferType, TransferStatus status) {
        this.id = id; this.beneficiaryId = beneficiaryId; this.debitAccountRib = debitAccountRib;
        this.amount = amount; this.description = description; this.date = date;
        this.transferType = transferType; this.status = status;
    }
    public String getId() { return id; }
    public String getBeneficiaryId() { return beneficiaryId; }
    public String getDebitAccountRib() { return debitAccountRib; }
    public BigDecimal getAmount() { return amount; }
    public String getDescription() { return description; }
    public LocalDateTime getDate() { return date; }
    public TransferType getTransferType() { return transferType; }
    public TransferStatus getStatus() { return status; }
    public String getRejectionReason() { return rejectionReason; }
    public void setStatus(TransferStatus status) { this.status = status; }
    public void setRejectionReason(String rejectionReason) { this.rejectionReason = rejectionReason; }
}
