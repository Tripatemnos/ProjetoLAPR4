package eapli.shodrone.maintenanceType.application;

import eapli.shodrone.maintenanceType.dto.MaintenanceTypeDTO;

public class ListMaintenanceTypeController {

    private final ListMaintenanceTypeService service;

    public ListMaintenanceTypeController() {
        this.service = new ListMaintenanceTypeService();
    }

    public ListMaintenanceTypeController(ListMaintenanceTypeService service) {
        this.service = service;
    }

    public Iterable<MaintenanceTypeDTO> listAllMaintenanceTypes() {
        return service.listAllMaintenanceTypes();
    }
}
