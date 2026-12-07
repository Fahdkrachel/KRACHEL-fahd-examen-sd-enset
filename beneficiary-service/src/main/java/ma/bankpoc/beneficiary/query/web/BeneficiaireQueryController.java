package ma.bankpoc.beneficiary.query.web;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import ma.bankpoc.beneficiary.domain.TypePersonne;
import ma.bankpoc.beneficiary.query.model.BeneficiaireEntity;
import ma.bankpoc.beneficiary.query.queries.BeneficiaireParId;
import ma.bankpoc.beneficiary.query.queries.BeneficiaireParRib;
import ma.bankpoc.beneficiary.query.queries.BeneficiairesParTypePersonne;
import ma.bankpoc.beneficiary.query.queries.BeneficiairesResponse;
import ma.bankpoc.beneficiary.query.queries.TousLesBeneficiaires;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/beneficiaires")
@Tag(name = "Bénéficiaires - requêtes")
public class BeneficiaireQueryController {
    private final QueryGateway queryGateway;

    public BeneficiaireQueryController(QueryGateway queryGateway) {
        this.queryGateway = queryGateway;
    }

    @GetMapping
    @Operation(summary = "Lister les bénéficiaires")
    public List<BeneficiaireEntity> tous() {
        return queryGateway.query(new TousLesBeneficiaires(),
                ResponseTypes.instanceOf(BeneficiairesResponse.class)).join().getBeneficiaires();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Rechercher par identifiant")
    public ResponseEntity<BeneficiaireEntity> parId(@PathVariable String id) {
        BeneficiaireEntity beneficiary = queryGateway.query(
                new BeneficiaireParId(id), BeneficiaireEntity.class).join();
        return ResponseEntity.ofNullable(beneficiary);
    }

    @GetMapping("/rib/{rib}")
    @Operation(summary = "Rechercher par RIB")
    public ResponseEntity<BeneficiaireEntity> parRib(@PathVariable String rib) {
        BeneficiaireEntity beneficiary = queryGateway.query(
                new BeneficiaireParRib(rib), BeneficiaireEntity.class).join();
        return ResponseEntity.ofNullable(beneficiary);
    }

    @GetMapping("/type/{typePersonne}")
    @Operation(summary = "Filtrer par type de personne")
    public List<BeneficiaireEntity> parType(@PathVariable TypePersonne typePersonne) {
        return queryGateway.query(new BeneficiairesParTypePersonne(typePersonne),
                ResponseTypes.instanceOf(BeneficiairesResponse.class)).join().getBeneficiaires();
    }
}
