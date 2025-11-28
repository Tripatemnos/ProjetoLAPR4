package eapli.shodrone.drone.domain;

import jakarta.persistence.Embeddable;
import jakarta.persistence.Column;
import lombok.*;

import java.util.Objects;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UsageTime {

    @Column(name = "usage_time", nullable = false)
    private long value; // tempo em minutos

    public static UsageTime of(long value) {
        if (value < 0) throw new IllegalArgumentException("Usage time cannot be negative");
        return new UsageTime(value);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        UsageTime usageTime = (UsageTime) o;
        return value == usageTime.value;
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }

    @Override
    public String toString() {
        return value + " min";
    }
}