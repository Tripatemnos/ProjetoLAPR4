package eapli.shodrone.droneModel.domain;

import eapli.framework.domain.model.AggregateRoot;
import eapli.shodrone.drone.domain.Drone;
import eapli.shodrone.shared.domain.Name;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "drone_model")
public class DroneModel implements AggregateRoot<UUID> {

    @Id
    @GeneratedValue
    private UUID modelId;

    @Embedded
    @Column(name = "name1", nullable = false, unique = true)
    private Name name;

    @ElementCollection
    @CollectionTable(name = "drone_model_programming_languages", joinColumns = @JoinColumn(name = "drone_model_id"))
    private List<ProgrammingLanguage> programmingLanguages;

    @ElementCollection
    @CollectionTable(name = "wind_tolerance_rule", joinColumns = @JoinColumn(name = "drone_model_id"))
    private List<WindToleranceRule> windToleranceRules;

    @OneToMany(mappedBy = "droneModel")
    private List<Drone> drones;

    public static DroneModel create(Name name, List<ProgrammingLanguage> programmingLanguages, List<WindToleranceRule> windToleranceRules) {
        if (name == null) throw new IllegalArgumentException("Name is required");
        return DroneModel.builder()
                .name(name)
                .programmingLanguages(programmingLanguages)
                .windToleranceRules(windToleranceRules)
                .build();
    }

    @Override
    public UUID identity() {
        return modelId;
    }

    @Override
    public boolean sameAs(Object other) {
        if (this == other) return true;
        if (other == null || getClass() != other.getClass()) return false;
        DroneModel that = (DroneModel) other;
        return Objects.equals(modelId, that.modelId)
                && Objects.equals(name, that.name);
    }
}