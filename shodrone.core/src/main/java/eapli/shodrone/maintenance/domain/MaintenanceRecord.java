package eapli.shodrone.maintenance.domain;

import eapli.framework.domain.model.AggregateRoot;
import eapli.shodrone.drone.domain.Drone;
import eapli.shodrone.maintenanceType.domain.MaintenanceType;
import eapli.shodrone.shared.domain.Date;
import eapli.shodrone.shared.domain.Description;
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
@Table(name = "maintenance_record")
public class MaintenanceRecord implements AggregateRoot<UUID> {

    @Id
    @GeneratedValue
    private UUID maintenanceRecordId;

    @ManyToOne(optional = false)
    private MaintenanceType maintenanceType;

    @Embedded
    @AttributeOverride(name = "startingDate", column = @Column(name = "starting_date", nullable = false))
    private Date startingDate;

    @Embedded
    @AttributeOverride(name = "endingDate", column = @Column(name = "ending_date", nullable = false))
    private Date endingDate;

    @Embedded
    @AttributeOverride(name = "description", column = @Column(name = "description", nullable = false))
    private Description description;

    @Embedded
    @AttributeOverride(name = "resetsUsage", column = @Column(name = "resets_usage", nullable = false))
    private ResetsUsage resetsUsage;

    @ManyToOne
    @JoinColumn(name = "drone_id")
    private Drone drone;

    public static MaintenanceRecord create(
            MaintenanceType maintenanceType,
            Date startingDate,
            Date endingDate,
            Description description,
            ResetsUsage resetsUsage
    ) {
        if (maintenanceType == null) throw new IllegalArgumentException("MaintenanceType is required");
        if (startingDate == null) throw new IllegalArgumentException("StartingDate is required");
        if (endingDate == null) throw new IllegalArgumentException("EndingDate is required");
        if (description == null) throw new IllegalArgumentException("Description is required");
        if (resetsUsage == null) throw new IllegalArgumentException("ResetsUsage is required");

        return MaintenanceRecord.builder()
                .maintenanceType(maintenanceType)
                .startingDate(startingDate)
                .endingDate(endingDate)
                .description(description)
                .resetsUsage(resetsUsage)
                .build();
    }

    @Override
    public UUID identity() {
        return maintenanceRecordId;
    }

    @Override
    public boolean sameAs(Object other) {
        if (this == other) return true;
        if (other == null || getClass() != other.getClass()) return false;
        MaintenanceRecord that = (MaintenanceRecord) other;
        return Objects.equals(maintenanceRecordId, that.maintenanceRecordId)
                && Objects.equals(maintenanceType, that.maintenanceType)
                && Objects.equals(startingDate, that.startingDate)
                && Objects.equals(endingDate, that.endingDate)
                && Objects.equals(description, that.description)
                && Objects.equals(resetsUsage, that.resetsUsage);
    }
}