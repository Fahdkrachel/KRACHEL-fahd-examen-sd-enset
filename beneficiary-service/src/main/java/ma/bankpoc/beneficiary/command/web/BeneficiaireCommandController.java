package ma.bankpoc.beneficiary.command.web;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import ma.bankpoc.beneficiary.command.commands.CreerBeneficiaire;
import ma.bankpoc.beneficiary.command.commands.ModifierBeneficiaire;
import ma.bankpoc.beneficiary.command.commands.SupprimerBeneficiaire;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.UUID;

@RestController
@RequestMapping("/api/beneficiaires")
@Tag(name = "Bénéficiaires - commandes")
public class BeneficiaireCommandController {
    private final CommandGateway commandGateway;

    public BeneficiaireCommandController(CommandGateway commandGateway) {
        this.commandGateway = commandGateway;
    }

    @PostMapping
    @Operation(summary = "Créer un bénéficiaire", description = "Valide les champs et le RIB avant d'émettre l'événement de création.")
    public ResponseEntity<BeneficiaireCreeResponse> creer(@RequestBody BeneficiaireRequest request) {
        String id = UUID.randomUUID().toString();
        commandGateway.sendAndWait(new CreerBeneficiaire(
                id, request.getNom(), request.getPrenom(), request.getRib(), request.getTypePersonne()));
        return ResponseEntity.created(URI.create("/api/beneficiaires/" + id))
                .body(new BeneficiaireCreeResponse(id));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Modifier un bénéficiaire", description = "Remplace toutes les informations du bénéficiaire.")
    public ResponseEntity<Void> modifier(@PathVariable String id, @RequestBody BeneficiaireRequest request) {
        commandGateway.sendAndWait(new ModifierBeneficiaire(
                id, request.getNom(), request.getPrenom(), request.getRib(), request.getTypePersonne()));
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un bénéficiaire")
    public ResponseEntity<Void> supprimer(@PathVariable String id) {
        commandGateway.sendAndWait(new SupprimerBeneficiaire(id));
        return ResponseEntity.noContent().build();
    }
}
