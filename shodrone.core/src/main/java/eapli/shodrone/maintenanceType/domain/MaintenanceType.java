package eapli.shodrone.maintenanceType.domain;

import eapli.framework.domain.model.AggregateRoot;
import eapli.shodrone.shared.domain.Description;
import eapli.shodrone.shared.domain.Name;
import jakarta.persistence.*;
import lombok.*;

import java.util.Objects;
import java.util.UUID;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "maintenance_type")
public class MaintenanceType implements AggregateRoot<UUID> {

    @Id
    @GeneratedValue
    private UUID maintenanceTypeId;

    @Embedded
    @AttributeOverride(name = "name", column = @Column(name = "name", unique = true, nullable = false))
    private Name name;

    @Embedded
    @AttributeOverride(name = "description", column = @Column(name = "description", nullable = false))
    private Description description;

    public static MaintenanceType create(Name name, Description description) {
        if (name == null) throw new IllegalArgumentException("Name is required");
        if (description == null) throw new IllegalArgumentException("Description is required");
        return MaintenanceType.builder()
                .name(name)
                .description(description)
                .build();
    }

    @Override
    public UUID identity() {
        return maintenanceTypeId;
    }

    @Override
    public boolean sameAs(Object other) {
        if (this == other) return true;
        if (other == null || getClass() != other.getClass()) return false;
        MaintenanceType that = (MaintenanceType) other;
        return Objects.equals(maintenanceTypeId, that.maintenanceTypeId)
                && Objects.equals(name, that.name)
                && Objects.equals(description, that.description);
    }
}