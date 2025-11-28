package eapli.shodrone.maintenanceType.application;

import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import eapli.shodrone.maintenance.repositories.MaintenanceRecordRepository;
import eapli.shodrone.maintenanceType.domain.MaintenanceType;
import eapli.shodrone.maintenanceType.dto.MaintenanceTypeDTO;
import eapli.shodrone.maintenanceType.repositories.MaintenanceTypeRepository;
import eapli.shodrone.shared.domain.Description;
import eapli.shodrone.shared.domain.Name;

import java.util.UUID;

public class EditMaintenanceTypeService {

    private final MaintenanceTypeRepository maintenanceTypeRepository;
    private final MaintenanceRecordRepository maintenanceRecordRepository;

    public EditMaintenanceTypeService() {
        this.maintenanceTypeRepository = PersistenceContext.repositories().maintenanceTypes();
        this.maintenanceRecordRepository = PersistenceContext.repositories().maintenanceRecordRepository();
    }

    public EditMaintenanceTypeService(MaintenanceTypeRepository maintenanceTypeRepository, MaintenanceRecordRepository maintenanceRecordRepository) {
        this.maintenanceTypeRepository = maintenanceTypeRepository;
        this.maintenanceRecordRepository = maintenanceRecordRepository;
    }

    public MaintenanceTypeDTO editMaintenanceType(UUID id, String newName, String newDescription) {
        MaintenanceType mt = maintenanceTypeRepository.ofIdentity(id)
                .orElseThrow(() -> new IllegalArgumentException("MaintenanceType not found"));

        if (maintenanceRecordRepository.existsByMaintenanceType(id)) {
            throw new IllegalStateException("Cannot edit MaintenanceType with existing records");
        }

        mt.setName(new Name(newName));
        mt.setDescription(new Description(newDescription));
        maintenanceTypeRepository.save(mt);

        return MaintenanceTypeDTO.builder()
                .name(mt.getName())
                .description(mt.getDescription())
                .build();
    }
}