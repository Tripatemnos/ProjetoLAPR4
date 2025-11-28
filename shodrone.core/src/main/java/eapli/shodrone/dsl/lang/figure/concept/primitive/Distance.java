package eapli.shodrone.dsl.lang.figure.concept.primitive;

import lombok.EqualsAndHashCode;
import lombok.ToString;
import eapli.shodrone.dsl.lang.figure.concept.Variable;
import eapli.shodrone.dsl.lang.figure.concept.VariableType;

@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@ToString
public class Distance implements Variable {
    private final String name;
    private final boolean assigned;
    private double value;

    public Distance(String name) {
        this.name = name;
        this.assigned = false;
    }

    public Distance(String name, double value) {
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
        return VariableType.DISTANCE;
    }

    @Override
    public boolean hasValue() {
        return assigned;
    }

    @Override
    public Object[] getValue() {
        return new Object[]{value};
    }

    public double asDouble(){
        return this.value;
    }


}
