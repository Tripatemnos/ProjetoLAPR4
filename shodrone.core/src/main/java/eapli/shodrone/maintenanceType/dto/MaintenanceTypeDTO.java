package eapli.shodrone.maintenanceType.dto;

import eapli.shodrone.maintenanceType.domain.MaintenanceType;
import eapli.shodrone.shared.domain.Description;
import eapli.shodrone.shared.domain.Name;
import lombok.*;

import java.util.UUID;
import java.util.Objects;


@Getter
@Setter
@AllArgsConstructor
@Builder
public class MaintenanceTypeDTO {
    public final UUID id;
    public final Name name;
    public final Description description;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        MaintenanceTypeDTO that = (MaintenanceTypeDTO) o;
        return Objects.equals(id, that.id)
                && Objects.equals(name, that.name)
                && Objects.equals(description, that.description);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, description);
    }
}

