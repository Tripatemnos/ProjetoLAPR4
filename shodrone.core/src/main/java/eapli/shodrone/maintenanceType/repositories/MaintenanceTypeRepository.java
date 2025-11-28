package eapli.shodrone.maintenanceType.repositories;

import eapli.framework.domain.repositories.DomainRepository;
import eapli.shodrone.maintenanceType.domain.MaintenanceType;
import eapli.shodrone.shared.domain.Name;

import java.util.Optional;
import java.util.UUID;

public interface MaintenanceTypeRepository extends DomainRepository<UUID, MaintenanceType> {

    /**
     * Procura um MaintenanceType pelo seu nome.
     *
     * @param name o value object Name
     * @return Optional<MaintenanceType>
     */
    Optional<MaintenanceType> findMaintenanceByName(Name name);

}