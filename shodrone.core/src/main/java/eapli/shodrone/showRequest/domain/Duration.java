package eapli.shodrone.showRequest.domain;

import jakarta.persistence.Embeddable;
import lombok.*;

@Embeddable
@Getter
@Setter
@NoArgsConstructor

public class Duration {

    private int minutes1;
    private int seconds1;

    public Duration(int minutes, int seconds) {
        if (minutes < 0 || seconds < 0) {
            throw new IllegalArgumentException("Minutes and seconds must be non-negative.");
        }

        // Normaliza segundos para minutos
        minutes += seconds / 60;
        seconds = seconds % 60;

        if (minutes > 30 || (minutes == 30 && seconds > 0)) {
            throw new IllegalArgumentException("Maximum duration is 30 minutes.");
        }

        this.minutes1 = minutes;
        this.seconds1 = seconds;
    }
}