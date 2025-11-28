package eapli.shodrone.maintenanceType.repositories;

import eapli.shodrone.maintenanceType.domain.MaintenanceType;

import java.util.List;

public interface MaintenanceTypeReportingRepository {
    List<MaintenanceType> listAll();
}
