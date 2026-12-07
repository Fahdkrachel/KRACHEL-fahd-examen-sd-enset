package ma.bankpoc.transfer.command.commands;

public class CancelTransfer {
    private String id;
    public CancelTransfer() { }
    public CancelTransfer(String id) { this.id = id; }
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
}
