package ma.bankpoc.transfer.command.events;

public class TransferExecuted {
    private String id;
    public TransferExecuted() { }
    public TransferExecuted(String id) { this.id = id; }
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
}
