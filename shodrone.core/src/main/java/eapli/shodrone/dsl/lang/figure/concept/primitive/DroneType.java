package eapli.shodrone.dsl.lang.figure.concept.primitive;

import lombok.EqualsAndHashCode;
import lombok.ToString;
import eapli.shodrone.dsl.lang.figure.concept.Variable;
import eapli.shodrone.dsl.lang.figure.concept.VariableType;

@ToString
@EqualsAndHashCode
public class DroneType implements Variable {
    private String name;

    public DroneType(String name) {
        this.name = name;
    }

    @Override
    public String name() {
        return name;
    }

    @Override
    public VariableType type() {
        return VariableType.DRONE_TYPE;
    }

    @Override
    public boolean hasValue() {
        return true;
    }

    @Override
    public Object[] getValue() {
        return null;
    }
}
