package eapli.shodrone.customer.domain;

import jakarta.persistence.Embeddable;
import lombok.*;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Position {
    private String title;

    public static Position fromString(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("position is empty.");
        }
        return new Position(title.trim());
    }
}