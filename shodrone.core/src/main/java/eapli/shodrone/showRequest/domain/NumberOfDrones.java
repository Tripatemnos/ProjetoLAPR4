package eapli.shodrone.showRequest.domain;

import jakarta.persistence.Embeddable;
import lombok.*;

@Embeddable
@Getter
@Setter
@NoArgsConstructor

public class NumberOfDrones {

    private int numberOfDrones;

    public NumberOfDrones(int value) {
        if (value <= 0) {
            throw new IllegalArgumentException("The number of drones must be greater than zero.");
        }
        this.numberOfDrones = value;
    }

    public int value() {
        return numberOfDrones;
    }
}