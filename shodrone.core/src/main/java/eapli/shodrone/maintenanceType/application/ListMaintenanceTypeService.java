package eapli.shodrone.maintenanceType.application;

import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import eapli.shodrone.maintenanceType.domain.MaintenanceType;
import eapli.shodrone.maintenanceType.dto.MaintenanceTypeDTO;
import eapli.shodrone.maintenanceType.repositories.MaintenanceTypeReportingRepository;

import java.util.ArrayList;
import java.util.List;

public class ListMaintenanceTypeService {

    private final MaintenanceTypeReportingRepository repository;


    public ListMaintenanceTypeService() {
        this.repository = PersistenceContext.repositories().maintenanceTypeReportingRepository();
    }



    public ListMaintenanceTypeService(MaintenanceTypeReportingRepository repository) {
        this.repository = repository;
    }

    public List<MaintenanceTypeDTO> listAllMaintenanceTypes() {
        Iterable<MaintenanceType> types = repository.listAll();
        List<MaintenanceTypeDTO> dtos = new ArrayList<>();
        for (MaintenanceType type : types) {

            dtos.add(MaintenanceTypeDTO.builder()
                    .id(type.getMaintenanceTypeId())
                    .name(type.getName())
                    .description(type.getDescription())
                    .build());
        }
        return dtos;
    }
}
