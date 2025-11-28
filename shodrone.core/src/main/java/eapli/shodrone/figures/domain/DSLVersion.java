package eapli.shodrone.figures.domain;

import eapli.framework.domain.model.ValueObject;
import jakarta.persistence.Embeddable;
import lombok.*;

@Embeddable
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@EqualsAndHashCode
@ToString
public class DSLVersion implements ValueObject {
    private Long version;


    public static DSLVersion of(final Long version) {
        assert version!=null && version>=0;
        return new DSLVersion(version);
    }

    public long asLong() {
        return version;
    }
}
