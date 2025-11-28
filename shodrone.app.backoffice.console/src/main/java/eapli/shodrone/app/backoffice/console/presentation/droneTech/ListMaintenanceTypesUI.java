package eapli.shodrone.app.backoffice.console.presentation.droneTech;

import eapli.framework.presentation.console.AbstractUI;
import eapli.shodrone.maintenanceType.application.ListMaintenanceTypeController;
import eapli.shodrone.maintenanceType.domain.MaintenanceType;
import eapli.shodrone.maintenanceType.dto.MaintenanceTypeDTO;

public class ListMaintenanceTypesUI extends AbstractUI {

    private final ListMaintenanceTypeController controller = new ListMaintenanceTypeController();

    @Override
    protected boolean doShow() {
        System.out.println("\nTipos de Manutenção:");
        Iterable<MaintenanceTypeDTO> types = controller.listAllMaintenanceTypes();
        for (MaintenanceTypeDTO type : types) {
            System.out.printf("Nome: %s | Descrição: %s%n",
                    type.getName().getName(),
                    type.getDescription().getDescription());
        }
        return false;
    }

    @Override
    public String headline() {
        return "List Maintenance Types";
    }
}
