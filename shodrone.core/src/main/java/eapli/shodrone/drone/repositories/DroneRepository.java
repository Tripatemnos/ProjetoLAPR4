package eapli.shodrone.drone.repositories;

import eapli.framework.domain.repositories.DomainRepository;
import eapli.shodrone.drone.domain.Drone;
import eapli.shodrone.drone.domain.SerialNumber;
import eapli.shodrone.drone.domain.SyntaxStatus;

import java.util.Optional;
import java.util.UUID;

public interface DroneRepository extends DomainRepository<UUID, Drone> {
    Optional<Drone> findBySerialNumber(SerialNumber serialNumber);

    Iterable<Drone> findByStatus(SyntaxStatus status);

    Iterable<Drone> findAll();

    Drone save(Drone drone);
}