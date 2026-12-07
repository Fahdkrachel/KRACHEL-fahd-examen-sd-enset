package ma.bankpoc.transfer.command.commands;

public class ExecuteTransfer {
    private String id;
    public ExecuteTransfer() { }
    public ExecuteTransfer(String id) { this.id = id; }
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
}
