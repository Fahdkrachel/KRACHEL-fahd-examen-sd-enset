package ma.bankpoc.transfer.command.exception;

public class TransferBusinessException extends RuntimeException {
    public TransferBusinessException(String message) {
        super(message);
    }
}
