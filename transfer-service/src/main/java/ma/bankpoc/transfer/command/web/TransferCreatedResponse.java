package ma.bankpoc.transfer.command.web;

public class TransferCreatedResponse {
    private String id;
    public TransferCreatedResponse() { }
    public TransferCreatedResponse(String id) { this.id = id; }
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
}
