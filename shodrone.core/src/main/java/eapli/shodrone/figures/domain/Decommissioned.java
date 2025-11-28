package eapli.shodrone.figures.domain;

import eapli.framework.domain.model.ValueObject;
import jakarta.persistence.Embeddable;
import lombok.*;

@Embeddable
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@EqualsAndHashCode
@ToString
@Getter
public class Decommissioned implements ValueObject {
    private boolean decommissioned;

    public static Decommissioned of(boolean decommissioned){
        return new Decommissioned(decommissioned);
    }

    public static Decommissioned not() {
        return new Decommissioned(false);
    }

    public static Decommissioned yes() {
        return new Decommissioned(true);
    }
}
