package ma.bankpoc.transfer.query.web;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import ma.bankpoc.transfer.domain.TransferStatus;
import ma.bankpoc.transfer.domain.TransferType;
import ma.bankpoc.transfer.query.model.TransferEntity;
import ma.bankpoc.transfer.query.queries.AllTransfers;
import ma.bankpoc.transfer.query.queries.TransferById;
import ma.bankpoc.transfer.query.queries.TransfersByBeneficiary;
import ma.bankpoc.transfer.query.queries.TransfersByPeriod;
import ma.bankpoc.transfer.query.queries.TransfersByStatus;
import ma.bankpoc.transfer.query.queries.TransfersByType;
import ma.bankpoc.transfer.query.queries.TransfersResponse;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/transfers")
@Tag(name = "Transfers - queries")
public class TransferQueryController {
    private final QueryGateway queryGateway;
    public TransferQueryController(QueryGateway queryGateway) { this.queryGateway = queryGateway; }

    @GetMapping
    @Operation(summary = "Lister les virements")
    public List<TransferEntity> all() {
        return queryGateway.query(new AllTransfers(), ResponseTypes.instanceOf(TransfersResponse.class))
                .join().getTransfers();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Rechercher un virement par identifiant")
    public ResponseEntity<TransferEntity> byId(@PathVariable String id) {
        return ResponseEntity.ofNullable(queryGateway.query(new TransferById(id),
                TransferEntity.class).join());
    }

    @GetMapping("/beneficiary/{beneficiaryId}")
    @Operation(summary = "Rechercher par bénéficiaire")
    public List<TransferEntity> byBeneficiary(@PathVariable String beneficiaryId) {
        return liste(new TransfersByBeneficiary(beneficiaryId));
    }

    @GetMapping("/status/{status}")
    @Operation(summary = "Filtrer par état")
    public List<TransferEntity> byStatus(@PathVariable TransferStatus status) {
        return liste(new TransfersByStatus(status));
    }

    @GetMapping("/type/{transferType}")
    @Operation(summary = "Filtrer par type")
    public List<TransferEntity> byType(@PathVariable TransferType transferType) {
        return liste(new TransfersByType(transferType));
    }

    @GetMapping("/period")
    @Operation(summary = "Filtrer par période (dates au format yyyy-MM-ddTHH:mm:ss)")
    public List<TransferEntity> byPeriod(@RequestParam LocalDateTime start, @RequestParam LocalDateTime end) {
        if (start.isAfter(end)) {
            throw new ma.bankpoc.transfer.command.exception.TransferBusinessException(
                    "La date de début doit précéder ou égaler la date de fin.");
        }
        return liste(new TransfersByPeriod(start, end));
    }

    private List<TransferEntity> liste(Object query) {
        return queryGateway.query(query, ResponseTypes.instanceOf(TransfersResponse.class))
                .join().getTransfers();
    }
}
