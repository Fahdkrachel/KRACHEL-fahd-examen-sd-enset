package ma.bankpoc.beneficiary.command.web;

public class ApiErreur {
    private String message;

    public ApiErreur() {
    }

    public ApiErreur(String message) {
        this.message = message;
    }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
}
