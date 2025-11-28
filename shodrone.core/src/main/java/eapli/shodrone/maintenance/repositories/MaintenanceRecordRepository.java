package eapli.shodrone.maintenance.repositories;

import eapli.framework.domain.repositories.DomainRepository;
import eapli.shodrone.maintenance.domain.MaintenanceRecord;

import java.util.UUID;

public interface MaintenanceRecordRepository extends DomainRepository<UUID, MaintenanceRecord> {

/**}
     * Lists all maintenance records.
     *
     * @return Iterable<MaintenanceRecord>
     */
    Iterable<MaintenanceRecord> findAll();

    /**
     * Saves a maintenance record.
     *
     * @param maintenanceRecord the maintenance record to save
     * @return the saved maintenance record
     */
    MaintenanceRecord save(MaintenanceRecord maintenanceRecord);

    long count();

    boolean existsByMaintenanceType(UUID maintenanceTypeId);

}