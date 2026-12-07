package ma.bankpoc.transfer.query.repository;

import ma.bankpoc.transfer.domain.TransferStatus;
import ma.bankpoc.transfer.domain.TransferType;
import ma.bankpoc.transfer.query.model.TransferEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface TransferRepository extends JpaRepository<TransferEntity, String> {
    List<TransferEntity> findAllByBeneficiaryId(String beneficiaryId);
    List<TransferEntity> findAllByStatus(TransferStatus status);
    List<TransferEntity> findAllByTransferType(TransferType transferType);
    List<TransferEntity> findAllByDateBetween(LocalDateTime start, LocalDateTime end);
}
