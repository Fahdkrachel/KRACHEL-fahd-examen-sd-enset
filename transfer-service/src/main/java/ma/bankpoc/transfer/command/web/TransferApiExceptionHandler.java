package ma.bankpoc.transfer.command.web;

import ma.bankpoc.transfer.command.exception.TransferBusinessException;
import org.axonframework.commandhandling.CommandExecutionException;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class TransferApiExceptionHandler {
    @ExceptionHandler(TransferBusinessException.class)
    public ResponseEntity<ApiError> business(TransferBusinessException exception) {
        return ResponseEntity.badRequest().body(new ApiError(exception.getMessage()));
    }

    @ExceptionHandler(CommandExecutionException.class)
    public ResponseEntity<ApiError> axon(CommandExecutionException exception) {
        return ResponseEntity.badRequest().body(new ApiError(
                "Commande refusée : le virement doit être PENDING et respecter les règles métier."));
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ApiError> invalidBody(HttpMessageNotReadableException exception) {
        return ResponseEntity.badRequest().body(new ApiError("Corps JSON ou valeur de type invalide."));
    }

    public static class ApiError {
        private String message;
        public ApiError() { }
        public ApiError(String message) { this.message = message; }
        public String getMessage() { return message; }
        public void setMessage(String message) { this.message = message; }
    }
}
