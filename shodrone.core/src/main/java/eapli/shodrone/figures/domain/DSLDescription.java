package eapli.shodrone.figures.domain;

import eapli.framework.domain.model.ValueObject;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.*;

@Embeddable
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@EqualsAndHashCode
@ToString
public class DSLDescription implements ValueObject {
    @Column(length = 500, nullable = false)
    private String description;
    
    public static DSLDescription of(String description){
        assert description!=null && !description.isBlank();
        return new DSLDescription(description);
    }

    public String asString() {
        return description;
    }
}
