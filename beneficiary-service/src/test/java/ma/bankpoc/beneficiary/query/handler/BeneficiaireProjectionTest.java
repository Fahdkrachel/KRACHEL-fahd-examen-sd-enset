package ma.bankpoc.beneficiary.query.handler;

import ma.bankpoc.beneficiary.command.events.BeneficiaireCree;
import ma.bankpoc.beneficiary.command.events.BeneficiaireModifie;
import ma.bankpoc.beneficiary.command.events.BeneficiaireSupprime;
import ma.bankpoc.beneficiary.domain.TypePersonne;
import ma.bankpoc.beneficiary.query.model.BeneficiaireEntity;
import ma.bankpoc.beneficiary.query.repository.BeneficiaireRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class BeneficiaireProjectionTest {
    private static final String RIB_VALIDE = "123456789012345678901236";

    @Autowired
    private BeneficiaireRepository repository;

    @Test
    void appliqueLesEvenementsSurLaProjectionH2() {
        BeneficiaireProjection projection = new BeneficiaireProjection(repository);

        projection.on(new BeneficiaireCree(
                "benef-1", "El Amrani", "Sara", RIB_VALIDE, TypePersonne.PHYSIQUE));

        Optional<BeneficiaireEntity> cree = repository.findById("benef-1");
        assertTrue(cree.isPresent());
        assertEquals("El Amrani", cree.get().getNom());

        projection.on(new BeneficiaireModifie(
                "benef-1", "Bennani", "Salma", RIB_VALIDE, TypePersonne.MORALE));

        BeneficiaireEntity modifie = repository.findById("benef-1").orElseThrow();
        assertEquals("Bennani", modifie.getNom());
        assertEquals(TypePersonne.MORALE, modifie.getTypePersonne());

        projection.on(new BeneficiaireSupprime("benef-1"));
        assertFalse(repository.existsById("benef-1"));
    }
}
