// shodrone.core/src/main/java/eapli/shodrone/droneModel/domain/WindToleranceRule.java
package eapli.shodrone.droneModel.domain;

import jakarta.persistence.Embeddable;
import lombok.*;

@Embeddable
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WindToleranceRule {
    private float minSpeed;
    private float maxSpeed;
    private float tolerance;
    private boolean safeToFly;
}