package ma.bankpoc.beneficiary.query.repository;

import ma.bankpoc.beneficiary.domain.TypePersonne;
import ma.bankpoc.beneficiary.query.model.BeneficiaireEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BeneficiaireRepository extends JpaRepository<BeneficiaireEntity, String> {
    Optional<BeneficiaireEntity> findFirstByRib(String rib);
    List<BeneficiaireEntity> findAllByTypePersonne(TypePersonne typePersonne);
}
