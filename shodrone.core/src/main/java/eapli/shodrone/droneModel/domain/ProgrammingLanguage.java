package eapli.shodrone.droneModel.domain;

import eapli.shodrone.shared.domain.Name;
import eapli.shodrone.shared.domain.Version;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Embedded;
import lombok.*;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProgrammingLanguage {

    @Embedded
    private Name name;

    @Embedded
    private Version version;
}