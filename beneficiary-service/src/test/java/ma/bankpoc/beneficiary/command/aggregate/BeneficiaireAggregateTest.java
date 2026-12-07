package ma.bankpoc.beneficiary.command.aggregate;

import ma.bankpoc.beneficiary.command.commands.CreerBeneficiaire;
import ma.bankpoc.beneficiary.command.commands.ModifierBeneficiaire;
import ma.bankpoc.beneficiary.command.commands.SupprimerBeneficiaire;
import ma.bankpoc.beneficiary.command.events.BeneficiaireCree;
import ma.bankpoc.beneficiary.command.events.BeneficiaireModifie;
import ma.bankpoc.beneficiary.command.events.BeneficiaireSupprime;
import ma.bankpoc.beneficiary.command.exception.RegleMetierException;
import ma.bankpoc.beneficiary.domain.TypePersonne;
import org.axonframework.test.aggregate.AggregateTestFixture;
import org.axonframework.test.aggregate.FixtureConfiguration;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class BeneficiaireAggregateTest {
    private static final String RIB_VALIDE = "123456789012345678901236";
    private FixtureConfiguration<BeneficiaireAggregate> fixture;

    @BeforeEach
    void initialiserFixture() {
        fixture = new AggregateTestFixture<>(BeneficiaireAggregate.class);
    }

    @Test
    void creeUnBeneficiaireValideEtEmetUnEvenement() {
        fixture.givenNoPriorActivity()
                .when(new CreerBeneficiaire("benef-1", "El Amrani", "Sara", RIB_VALIDE, TypePersonne.PHYSIQUE))
                .expectSuccessfulHandlerExecution()
                .expectEvents(new BeneficiaireCree(
                        "benef-1", "El Amrani", "Sara", RIB_VALIDE, TypePersonne.PHYSIQUE));
    }

    @Test
    void rejetteUnRibInvalideSansEmettreDevenement() {
        fixture.givenNoPriorActivity()
                .when(new CreerBeneficiaire("benef-1", "El Amrani", "Sara",
                        "123456789012345678901237", TypePersonne.PHYSIQUE))
                .expectException(RegleMetierException.class)
                .expectExceptionMessage("RIB invalide : il doit contenir 24 chiffres et respecter la clé de contrôle.")
                .expectNoEvents();
    }

    @Test
    void rejetteLesChampsObligatoiresManquants() {
        fixture.givenNoPriorActivity()
                .when(new CreerBeneficiaire("benef-1", " ", "Sara", RIB_VALIDE, TypePersonne.PHYSIQUE))
                .expectException(RegleMetierException.class)
                .expectExceptionMessage("Le nom du bénéficiaire est obligatoire.")
                .expectNoEvents();

        fixture = new AggregateTestFixture<>(BeneficiaireAggregate.class);
        fixture.givenNoPriorActivity()
                .when(new CreerBeneficiaire("benef-1", "El Amrani", null, RIB_VALIDE, TypePersonne.PHYSIQUE))
                .expectException(RegleMetierException.class)
                .expectExceptionMessage("Le prénom du bénéficiaire est obligatoire.")
                .expectNoEvents();

        fixture = new AggregateTestFixture<>(BeneficiaireAggregate.class);
        fixture.givenNoPriorActivity()
                .when(new CreerBeneficiaire("benef-1", "El Amrani", "Sara", RIB_VALIDE, null))
                .expectException(RegleMetierException.class)
                .expectExceptionMessage("Le type de personne est obligatoire.")
                .expectNoEvents();
    }

    @Test
    void modifieUnBeneficiaireExistant() {
        BeneficiaireCree cree = new BeneficiaireCree(
                "benef-1", "El Amrani", "Sara", RIB_VALIDE, TypePersonne.PHYSIQUE);
        BeneficiaireModifie modifie = new BeneficiaireModifie(
                "benef-1", "Bennani", "Salma", RIB_VALIDE, TypePersonne.MORALE);

        fixture.given(cree)
                .when(new ModifierBeneficiaire("benef-1", "Bennani", "Salma", RIB_VALIDE, TypePersonne.MORALE))
                .expectSuccessfulHandlerExecution()
                .expectEvents(modifie);
    }

    @Test
    void supprimeUnBeneficiaireExistant() {
        BeneficiaireCree cree = new BeneficiaireCree(
                "benef-1", "El Amrani", "Sara", RIB_VALIDE, TypePersonne.PHYSIQUE);

        fixture.given(cree)
                .when(new SupprimerBeneficiaire("benef-1"))
                .expectSuccessfulHandlerExecution()
                .expectEvents(new BeneficiaireSupprime("benef-1"));
    }
}

