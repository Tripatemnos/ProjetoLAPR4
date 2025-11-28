package eapli.shodrone.maintenance.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.*;
import java.util.Objects;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ResetsUsage {

    @Column(name = "resets_usage", nullable = false)
    private int resetsUsage;

    public static ResetsUsage of(int resetsUsage) {
        if (resetsUsage < 0) throw new IllegalArgumentException("ResetsUsage não pode ser negativo");
        return new ResetsUsage(resetsUsage);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ResetsUsage that = (ResetsUsage) o;
        return resetsUsage == that.resetsUsage;
    }

    @Override
    public int hashCode() {
        return Objects.hash(resetsUsage);
    }
}