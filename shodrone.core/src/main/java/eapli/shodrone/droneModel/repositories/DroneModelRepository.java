package eapli.shodrone.droneModel.repositories;

import eapli.framework.domain.repositories.DomainRepository;
import eapli.shodrone.droneModel.domain.DroneModel;
import eapli.shodrone.shared.domain.Name;

import java.util.Optional;
import java.util.UUID;

public interface DroneModelRepository extends DomainRepository<UUID, DroneModel> {
    Optional<DroneModel> findByName(Name name);

    Iterable<DroneModel> findAll();

    DroneModel save(DroneModel droneModel);
}