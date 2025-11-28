package eapli.shodrone.drone.domain;

import jakarta.persistence.Embeddable;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.*;

import java.io.Serializable;

@Embeddable
@Getter
@NoArgsConstructor
@EqualsAndHashCode
public class Syntax implements Serializable {
    private String syntax;

    @Enumerated(EnumType.STRING)
    private SyntaxStatus status;

    public Syntax(String value, SyntaxStatus status) {
        if (value == null || value.isBlank())
            throw new IllegalArgumentException("Syntax cannot be null or blank");
        if (status == null)
            throw new IllegalArgumentException("SyntaxStatus cannot be null");
        this.syntax = value;
        this.status = status;
    }

    @Override
    public String toString() {
        return syntax + " [" + status + "]";
    }
}