package ma.bankpoc.beneficiary.command.aggregate;

import ma.bankpoc.beneficiary.command.commands.CreerBeneficiaire;
import ma.bankpoc.beneficiary.command.commands.ModifierBeneficiaire;
import ma.bankpoc.beneficiary.command.commands.SupprimerBeneficiaire;
import ma.bankpoc.beneficiary.command.events.BeneficiaireCree;
import ma.bankpoc.beneficiary.command.events.BeneficiaireModifie;
import ma.bankpoc.beneficiary.command.events.BeneficiaireSupprime;
import ma.bankpoc.beneficiary.command.exception.RegleMetierException;
import ma.bankpoc.beneficiary.domain.TypePersonne;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
public class BeneficiaireAggregate {
    @AggregateIdentifier
    private String id;
    private String nom;
    private String prenom;
    private String rib;
    private TypePersonne typePersonne;
    private boolean supprime;

    protected BeneficiaireAggregate() {
        // Constructeur utilisé par Axon pour reconstituer l'agrégat depuis ses événements.
    }

    @CommandHandler
    public BeneficiaireAggregate(CreerBeneficiaire command) {
        verifierDonnees(command.getId(), command.getNom(), command.getPrenom(),
                command.getRib(), command.getTypePersonne());
        AggregateLifecycle.apply(new BeneficiaireCree(
                command.getId(), command.getNom().trim(), command.getPrenom().trim(),
                command.getRib(), command.getTypePersonne()));
    }

    @CommandHandler
    public void traiter(ModifierBeneficiaire command) {
        verifierActif();
        verifierDonnees(command.getId(), command.getNom(), command.getPrenom(),
                command.getRib(), command.getTypePersonne());
        AggregateLifecycle.apply(new BeneficiaireModifie(
                id, command.getNom().trim(), command.getPrenom().trim(),
                command.getRib(), command.getTypePersonne()));
    }

    @CommandHandler
    public void traiter(SupprimerBeneficiaire command) {
        verifierActif();
        AggregateLifecycle.apply(new BeneficiaireSupprime(id));
    }

    @EventSourcingHandler
    public void appliquer(BeneficiaireCree event) {
        id = event.getId();
        nom = event.getNom();
        prenom = event.getPrenom();
        rib = event.getRib();
        typePersonne = event.getTypePersonne();
    }

    @EventSourcingHandler
    public void appliquer(BeneficiaireModifie event) {
        nom = event.getNom();
        prenom = event.getPrenom();
        rib = event.getRib();
        typePersonne = event.getTypePersonne();
    }

    @EventSourcingHandler
    public void appliquer(BeneficiaireSupprime event) {
        supprime = true;
    }

    private void verifierDonnees(String id, String nom, String prenom, String rib, TypePersonne typePersonne) {
        if (id == null || id.isBlank()) {
            throw new RegleMetierException("L'identifiant du bénéficiaire est obligatoire.");
        }
        if (nom == null || nom.isBlank()) {
            throw new RegleMetierException("Le nom du bénéficiaire est obligatoire.");
        }
        if (prenom == null || prenom.isBlank()) {
            throw new RegleMetierException("Le prénom du bénéficiaire est obligatoire.");
        }
        if (typePersonne == null) {
            throw new RegleMetierException("Le type de personne est obligatoire.");
        }
        if (!simulerValidationRestExterneDuRib(rib)) {
            throw new RegleMetierException(
                    "RIB invalide : il doit contenir 24 chiffres et respecter la clé de contrôle.");
        }
    }

    /**
     * Simule le service REST externe : 24 chiffres et dernier chiffre égal à la somme des 23 premiers modulo 10.
     */
    private boolean simulerValidationRestExterneDuRib(String rib) {
        if (rib == null || !rib.matches("[0-9]{24}")) {
            return false;
        }
        int somme = 0;
        for (int index = 0; index < 23; index++) {
            somme += rib.charAt(index) - '0';
        }
        return rib.charAt(23) - '0' == somme % 10;
    }

    private void verifierActif() {
        if (supprime) {
            throw new RegleMetierException("Le bénéficiaire a été supprimé et ne peut plus être modifié.");
        }
    }
}
