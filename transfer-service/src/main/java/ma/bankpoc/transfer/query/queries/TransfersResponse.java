package ma.bankpoc.transfer.query.queries;

import ma.bankpoc.transfer.query.model.TransferEntity;

import java.util.ArrayList;
import java.util.List;

public class TransfersResponse {
    private List<TransferEntity> transfers = new ArrayList<>();
    public TransfersResponse() { }
    public TransfersResponse(List<TransferEntity> transfers) { this.transfers = transfers; }
    public List<TransferEntity> getTransfers() { return transfers; }
    public void setTransfers(List<TransferEntity> transfers) { this.transfers = transfers; }
}
