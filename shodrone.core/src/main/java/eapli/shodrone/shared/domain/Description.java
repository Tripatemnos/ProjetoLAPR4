package eapli.shodrone.shared.domain;

import jakarta.persistence.Embeddable;
import jakarta.persistence.Column;
import lombok.*;

import java.util.Objects;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Description {

    @Column(name = "description1", nullable = false)
    private String description;

    public static Description of(String description) {
        if (description == null || description.isBlank())
            throw new IllegalArgumentException("Descrition is required");
        return new Description(description);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Description that = (Description) o;
        return Objects.equals(description, that.description);
    }

    @Override
    public int hashCode() {
        return Objects.hash(description);
    }
}