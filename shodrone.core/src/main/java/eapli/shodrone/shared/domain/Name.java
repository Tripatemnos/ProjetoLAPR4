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
public class Name {

    @Column(name = "name1", nullable = false, unique = true)
    private String name;

    public static Name of(String name) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Name is required");
        return new Name(name);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Name name1 = (Name) o;
        return Objects.equals(name, name1.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}