// shodrone.core/src/main/java/eapli/shodrone/drone/application/ValidateSyntaxController.java
package eapli.shodrone.drone.application;

import eapli.shodrone.drone.domain.Drone;
import eapli.shodrone.drone.domain.Syntax;
import eapli.shodrone.drone.domain.SyntaxStatus;
import eapli.shodrone.drone.repositories.DroneRepository;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ValidateSyntaxController {
    private final DroneRepository droneRepo = PersistenceContext.repositories().droneRepository();


    public List<Drone> allDronesByStatus(SyntaxStatus status) {
        List<Drone> drones = new ArrayList<>();
        droneRepo.findByStatus(status).forEach(drones::add);
        return drones;
    }

    public Optional<Drone> findDroneByIndex(List<Drone> drones, int index) {
        if (index < 0 || index >= drones.size()) return Optional.empty();
        return Optional.of(drones.get(index));
    }

    public void updateSyntaxStatus(Drone drone, SyntaxStatus status) {
        Syntax current = drone.getSyntax();
        if (current == null) throw new IllegalStateException("Drone does not have a syntax to validate.");
        drone.setSyntax(new Syntax(current.getSyntax(), status));
        droneRepo.save(drone);
    }
}