package ma.bankpoc.beneficiary.command.web;

import ma.bankpoc.beneficiary.command.exception.RegleMetierException;
import org.axonframework.commandhandling.CommandExecutionException;
import org.axonframework.modelling.command.AggregateNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class BeneficiaireExceptionHandler {
    @ExceptionHandler(RegleMetierException.class)
    public ResponseEntity<ApiErreur> regleMetier(RegleMetierException exception) {
        return ResponseEntity.badRequest().body(new ApiErreur(exception.getMessage()));
    }

    @ExceptionHandler(CommandExecutionException.class)
    public ResponseEntity<ApiErreur> commandeAxon(CommandExecutionException exception) {
        Throwable cause = exception.getCause();
        while (cause != null) {
            if (cause instanceof RegleMetierException regle) {
                return ResponseEntity.badRequest().body(new ApiErreur(regle.getMessage()));
            }
            if (cause instanceof AggregateNotFoundException) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(new ApiErreur("Le bénéficiaire demandé n'existe pas."));
            }
            cause = cause.getCause();
        }
        return ResponseEntity.badRequest()
                .body(new ApiErreur("Commande refusée : vérifiez le nom, le prénom, le type de personne et le RIB."));
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ApiErreur> corpsJsonInvalide(HttpMessageNotReadableException exception) {
        return ResponseEntity.badRequest()
                .body(new ApiErreur("Corps JSON invalide ou typePersonne absent ou invalide."));
    }
}
