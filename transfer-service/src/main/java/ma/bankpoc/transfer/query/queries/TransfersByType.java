package ma.bankpoc.transfer.query.queries;

import ma.bankpoc.transfer.domain.TransferType;

public class TransfersByType {
    private TransferType transferType;
    public TransfersByType() { }
    public TransfersByType(TransferType transferType) { this.transferType = transferType; }
    public TransferType getTransferType() { return transferType; }
    public void setTransferType(TransferType transferType) { this.transferType = transferType; }
}
