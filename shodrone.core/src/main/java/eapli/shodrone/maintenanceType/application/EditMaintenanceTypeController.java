package eapli.shodrone.maintenanceType.application;

import eapli.shodrone.maintenanceType.dto.MaintenanceTypeDTO;

import java.util.UUID;

public class EditMaintenanceTypeController {
    private final ListMaintenanceTypeService reportingService;
    private final EditMaintenanceTypeService service;

    public EditMaintenanceTypeController(EditMaintenanceTypeService service, ListMaintenanceTypeService reportingService) {
        this.service = service;
        this.reportingService = reportingService;
    }
    public EditMaintenanceTypeController(EditMaintenanceTypeService service) {
        this(service, new ListMaintenanceTypeService());
    }
    public EditMaintenanceTypeController() {
        this(new EditMaintenanceTypeService(), new ListMaintenanceTypeService());
    }
    public Iterable<MaintenanceTypeDTO> listAllMaintenanceTypes() {
        return reportingService.listAllMaintenanceTypes();
    }

    public MaintenanceTypeDTO editMaintenanceType(UUID id, String newName, String newDescription) {
        return service.editMaintenanceType(id, newName, newDescription);
    }
}