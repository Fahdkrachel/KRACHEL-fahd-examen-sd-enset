package ma.bankpoc.transfer.query.queries;

import ma.bankpoc.transfer.domain.TransferStatus;

public class TransfersByStatus {
    private TransferStatus status;
    public TransfersByStatus() { }
    public TransfersByStatus(TransferStatus status) { this.status = status; }
    public TransferStatus getStatus() { return status; }
    public void setStatus(TransferStatus status) { this.status = status; }
}
