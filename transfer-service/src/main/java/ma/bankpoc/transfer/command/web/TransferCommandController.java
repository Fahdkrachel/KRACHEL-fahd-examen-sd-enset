package ma.bankpoc.transfer.command.web;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.tags.Tag;
import ma.bankpoc.transfer.command.application.TransferCommandService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api/transfers")
@Tag(name = "Transfers - commands")
public class TransferCommandController {
    private final TransferCommandService service;

    public TransferCommandController(TransferCommandService service) {
        this.service = service;
    }

    @PostMapping
    @Operation(summary = "Créer un virement",
            description = "Le montant doit dépasser 100 DH et le bénéficiaire doit exister. INSTANT est exécuté après création.",
            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    content = @io.swagger.v3.oas.annotations.media.Content(examples = @ExampleObject(value =
                            "{\"beneficiaryId\":\"a1b2c3d4-e5f6-4789-8123-456789abcdef\",\"debitAccountRib\":\"123456789012345678901236\",\"amount\":250.00,\"description\":\"Facture\",\"transferType\":\"NORMAL\"}"))))
    public ResponseEntity<TransferCreatedResponse> create(@RequestBody TransferRequest request) {
        String id = service.create(request.getBeneficiaryId(), request.getDebitAccountRib(), request.getAmount(),
                request.getDescription(), request.getTransferType());
        return ResponseEntity.created(URI.create("/api/transfers/" + id)).body(new TransferCreatedResponse(id));
    }

    @PostMapping("/{id}/execute")
    @Operation(summary = "Exécuter un virement en attente")
    public ResponseEntity<Void> execute(@PathVariable String id) {
        service.execute(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/reject")
    @Operation(summary = "Rejeter un virement en attente")
    public ResponseEntity<Void> reject(@PathVariable String id,
                                       @RequestParam(defaultValue = "Rejet demandé") String reason) {
        service.reject(id, reason);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/cancel")
    @Operation(summary = "Annuler un virement en attente")
    public ResponseEntity<Void> cancel(@PathVariable String id) {
        service.cancel(id);
        return ResponseEntity.noContent().build();
    }
}
