package eapli.shodrone.figures.domain;

import eapli.framework.domain.model.AggregateRoot;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.UUID;

@Table(name = "FIGURE")
@Entity
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Builder
@Getter
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@ToString
public class Figure implements AggregateRoot<FigureID> {

//    @Id
//    @EqualsAndHashCode.Include
//    private String name;
    @EmbeddedId
    private FigureID figureID;

    @AttributeOverride(name = "version", column = @Column(name = "dsl_version", nullable = false))
    private DSLVersion dslVersion;
    @Enumerated(EnumType.STRING)
    // private Availability availability;
    private DSLDescription description;

//    @Version
//    private Long version;

    @ManyToOne(fetch = FetchType.EAGER, cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.DETACH, CascadeType.REFRESH})
    private Category category;

    @Embedded
    private KeyWords keyWords;

    private DSLCode dslCode;

    private Decommissioned decommissioned;

    @Embedded
    private Exclusivity exclusivity;

    @Column(name = "dsl_plugin_id", nullable = false)
    private String dslPluginId;


    @Override
    public boolean sameAs(Object other) {
        if (other instanceof AggregateRoot<?> aggregateRoot) {
            return aggregateRoot.identity().equals(this.identity());
        }
        return false;
    }

    @Override
    public FigureID identity() {
        //Necessary for immutability
        //noinspection BoxingBoxedValue
        return figureID;
    }

    public void decommission() {
        if (this.decommissioned.equals(Decommissioned.yes())) {
            throw new RuntimeException("Figure is already decommissioned!");
        }
        this.decommissioned = Decommissioned.yes();
    }

    public void makePublic() {
        this.exclusivity = Exclusivity.publicFigure();
    }

    public void makeExclusive(UUID customerId, LocalDate start, LocalDate end) {
        this.exclusivity = Exclusivity.exclusiveTo(customerId, start, end);
    }
}
