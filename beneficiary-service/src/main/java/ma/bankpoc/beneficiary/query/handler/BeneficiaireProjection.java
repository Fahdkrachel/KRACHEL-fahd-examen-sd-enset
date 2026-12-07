package ma.bankpoc.beneficiary.query.handler;

import ma.bankpoc.beneficiary.command.events.BeneficiaireCree;
import ma.bankpoc.beneficiary.command.events.BeneficiaireModifie;
import ma.bankpoc.beneficiary.command.events.BeneficiaireSupprime;
import ma.bankpoc.beneficiary.query.model.BeneficiaireEntity;
import ma.bankpoc.beneficiary.query.repository.BeneficiaireRepository;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Component;

@Component
public class BeneficiaireProjection {
    private final BeneficiaireRepository repository;

    public BeneficiaireProjection(BeneficiaireRepository repository) {
        this.repository = repository;
    }

    @EventHandler
    public void on(BeneficiaireCree event) {
        repository.save(new BeneficiaireEntity(event.getId(), event.getNom(), event.getPrenom(),
                event.getRib(), event.getTypePersonne()));
    }

    @EventHandler
    public void on(BeneficiaireModifie event) {
        repository.findById(event.getId()).ifPresent(beneficiaire -> {
            beneficiaire.setNom(event.getNom());
            beneficiaire.setPrenom(event.getPrenom());
            beneficiaire.setRib(event.getRib());
            beneficiaire.setTypePersonne(event.getTypePersonne());
            repository.save(beneficiaire);
        });
    }

    @EventHandler
    public void on(BeneficiaireSupprime event) {
        repository.deleteById(event.getId());
    }
}
