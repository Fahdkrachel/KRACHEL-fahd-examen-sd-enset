package ma.bankpoc.beneficiary.query.handler;

import ma.bankpoc.beneficiary.query.model.BeneficiaireEntity;
import ma.bankpoc.beneficiary.query.queries.BeneficiaireParId;
import ma.bankpoc.beneficiary.query.queries.BeneficiaireParRib;
import ma.bankpoc.beneficiary.query.queries.BeneficiaireExiste;
import ma.bankpoc.beneficiary.query.queries.BeneficiairesParTypePersonne;
import ma.bankpoc.beneficiary.query.queries.BeneficiairesResponse;
import ma.bankpoc.beneficiary.query.queries.TousLesBeneficiaires;
import ma.bankpoc.beneficiary.query.repository.BeneficiaireRepository;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class BeneficiaireQueryHandler {
    private final BeneficiaireRepository repository;

    public BeneficiaireQueryHandler(BeneficiaireRepository repository) {
        this.repository = repository;
    }

    @QueryHandler
    public BeneficiairesResponse handle(TousLesBeneficiaires query) {
        return new BeneficiairesResponse(repository.findAll());
    }

    @QueryHandler
    public BeneficiaireEntity handle(BeneficiaireParId query) {
        return repository.findById(query.getId()).orElse(null);
    }

    @QueryHandler
    public Boolean handle(BeneficiaireExiste query) {
        return repository.existsById(query.getId());
    }

    @QueryHandler
    public BeneficiaireEntity handle(BeneficiaireParRib query) {
        return repository.findFirstByRib(query.getRib()).orElse(null);
    }

    @QueryHandler
    public BeneficiairesResponse handle(BeneficiairesParTypePersonne query) {
        return new BeneficiairesResponse(repository.findAllByTypePersonne(query.getTypePersonne()));
    }
}
