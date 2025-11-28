package eapli.shodrone.persistence.impl.jpa;

import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.repositories.impl.jpa.JpaAutoTxRepository;
import eapli.shodrone.maintenanceType.dto.MaintenanceTypeDTO;
import eapli.shodrone.maintenanceType.repositories.MaintenanceTypeReportingRepository;
import org.springframework.stereotype.Repository;
import eapli.shodrone.maintenanceType.domain.MaintenanceType;

import java.util.List;
import java.util.UUID;

@Repository
public class JpaMaintenanceTypeReportingRepository extends JpaAutoTxRepository<MaintenanceTypeDTO, UUID, UUID>
        implements MaintenanceTypeReportingRepository {

    public JpaMaintenanceTypeReportingRepository(final TransactionalContext autoTx) {
        super("eapli.shodrone", "maintenanceTypeId");

    }

    @Override
    public List<MaintenanceType> listAll() {
        final var jpql = "SELECT m FROM MaintenanceType m";
        return entityManager().createQuery(jpql, MaintenanceType.class).getResultList();
    }
}
