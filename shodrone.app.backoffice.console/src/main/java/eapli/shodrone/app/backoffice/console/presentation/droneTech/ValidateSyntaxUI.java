package eapli.shodrone.app.backoffice.console.presentation.droneTech;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.shodrone.drone.application.ValidateSyntaxController;
import eapli.shodrone.drone.domain.Drone;
import eapli.shodrone.drone.domain.SyntaxStatus;

import java.util.List;
import java.util.Optional;

public class ValidateSyntaxUI extends AbstractUI {
    private final ValidateSyntaxController controller = new ValidateSyntaxController();

    @Override
    protected boolean doShow() {
        try {
            List<Drone> drones = controller.allDronesByStatus(SyntaxStatus.valueOf("REJECTED"));
            if (drones.isEmpty()) {
                System.out.println("No drones available.");
                return false;
            }
            System.out.println("Drone List:");
            for (int i = 0; i < drones.size(); i++) {
                Drone d = drones.get(i);
                System.out.printf("%d) Serial: %s ", i + 1, d.getSerialNumber().getSerialNumber());
            }
            int idx = Console.readInteger("Select the drone number:");
            Optional<Drone> droneOpt = controller.findDroneByIndex(drones, idx - 1);
            if (droneOpt.isEmpty()) {
                System.out.println("Invalid option.");
                return false;
            }
            Drone drone = droneOpt.get();

            System.out.println("Current syntax: " + drone.getSyntax());
            String op = Console.readLine("Accept (1) or Reject (2) the syntax?").trim().toUpperCase();
            if ("1".equals(op)) {
                controller.updateSyntaxStatus(drone, SyntaxStatus.ACCEPTED);
                System.out.println("Syntax accepted!");
            } else if ("2".equals(op)) {
                controller.updateSyntaxStatus(drone, SyntaxStatus.REJECTED);
                System.out.println("Syntax rejected!");
            } else {
                System.out.println("Invalid option.");
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        return false;
    }

    @Override
    public String headline() {
        return "Validate Syntax";
    }
}