package eapli.shodrone.dsl.lang.figure.concept.primitive;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;
import eapli.shodrone.dsl.lang.figure.concept.Variable;
import eapli.shodrone.dsl.lang.figure.concept.VariableType;

@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@ToString
public class Velocity implements Variable {
    @EqualsAndHashCode.Include
    private final String name;
    @Getter
    private final boolean assigned;
    private double value;


    public Velocity(String name) {
        this.name = name;
        this.assigned = false;
    }

    public Velocity(String name, double value) {
        this.name = name;
        this.value = value;
        this.assigned = true;
    }


    @Override
    public String name() {
        return name;
    }

    @Override
    public VariableType type() {
        return VariableType.VELOCITY;
    }

    @Override
    public boolean hasValue() {
        return assigned;
    }

    @Override
    public Object[] getValue() {
        return new Object[]{value};
    }

    public double velocity() {
        return value;
    }
}
