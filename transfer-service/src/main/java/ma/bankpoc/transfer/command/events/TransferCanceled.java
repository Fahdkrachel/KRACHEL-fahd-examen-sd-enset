package ma.bankpoc.transfer.command.events;

public class TransferCanceled {
    private String id;
    public TransferCanceled() { }
    public TransferCanceled(String id) { this.id = id; }
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
}
