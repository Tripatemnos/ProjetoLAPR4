package eapli.shodrone.maintenanceType.application;

import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import eapli.shodrone.maintenanceType.domain.MaintenanceType;
import eapli.shodrone.maintenanceType.repositories.MaintenanceTypeRepository;
import eapli.shodrone.shared.domain.Name;
import eapli.shodrone.shared.domain.Description;

public class AddMaintenanceTypeController {

    private final MaintenanceTypeRepository repository ;

    // Construtor padrão para uso normal
    public AddMaintenanceTypeController() {
        this.repository = PersistenceContext.repositories().maintenanceTypes();
    }

    // Construtor para injeção de dependências (testes)
    public AddMaintenanceTypeController(MaintenanceTypeRepository repository) {
        this.repository = repository;
    }

    public MaintenanceType addMaintenanceType(String name, String description) {
        if (name == null || name.isBlank())
            throw new IllegalArgumentException("Name empty or null");
        if (description == null || description.isBlank())
            throw new IllegalArgumentException("Description empty or null");

        Name nameVO = new Name(name);
        Description descVO = new Description(description);

        if (repository.findMaintenanceByName(nameVO).isPresent())
            throw new IllegalArgumentException("Name already exists");

        MaintenanceType mt = new MaintenanceType(java.util.UUID.randomUUID(), nameVO, descVO);
        repository.save(mt);
        return mt;
    }
}