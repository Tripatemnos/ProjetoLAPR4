package eapli.shodrone.drone.domain;

import eapli.framework.domain.model.AggregateRoot;
import eapli.shodrone.droneModel.domain.DroneModel;
import eapli.shodrone.maintenance.domain.MaintenanceRecord;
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
@Table(name = "drone")
public class Drone implements AggregateRoot<UUID> {

    @Id
    @GeneratedValue 
    private UUID droneId;

    @Embedded
    @AttributeOverride(name = "serial_number", column = @Column(name = "serial_number", nullable = false, unique = true))
    private SerialNumber serialNumber;

    @Embedded
    @AttributeOverride(name = "usage_time", column = @Column(name = "usage_time"))
    private UsageTime usageTime;

    @Embedded
    @AttributeOverride(name = "syntax", column = @Column(name = "syntax"))
    private Syntax syntax;

    @Enumerated(EnumType.STRING)
    @Column(name = "drone_status",nullable = false)
    private DroneStatus status;

    @OneToMany(mappedBy = "drone")
    private List<MaintenanceRecord> maintenanceRecords;

    @ManyToOne
    @JoinColumn(name = "drone_model_id", nullable = false)
    private DroneModel droneModel;

    public static Drone create(SerialNumber serialNumber, UsageTime usageTime, Syntax syntax, DroneStatus status) {
        if (serialNumber == null)
            throw new IllegalArgumentException("SerialNumber is required");
        if (status == null)
            throw new IllegalArgumentException("Status is required");

        return Drone.builder()
                .serialNumber(serialNumber)
                .usageTime(usageTime)
                .syntax(syntax)
                .status(status)
                .build();
    }

    @Override
    public UUID identity() {
        return droneId;
    }

    @Override
    public boolean sameAs(Object other) {
        if (this == other) return true;
        if (other == null || getClass() != other.getClass()) return false;
        Drone that = (Drone) other;
        return Objects.equals(droneId, that.droneId)
                && Objects.equals(serialNumber, that.serialNumber)
                && Objects.equals(usageTime, that.usageTime)
                && Objects.equals(syntax, that.syntax)
                && status == that.status;
    }
}