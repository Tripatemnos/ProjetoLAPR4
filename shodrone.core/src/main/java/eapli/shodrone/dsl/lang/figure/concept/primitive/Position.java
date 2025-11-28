package eapli.shodrone.dsl.lang.figure.concept.primitive;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;
import eapli.shodrone.dsl.lang.figure.concept.Variable;
import eapli.shodrone.dsl.lang.figure.concept.VariableType;

@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@ToString
public class Position implements Variable {

    @EqualsAndHashCode.Include
    private final String name;
    @Getter
    private double x;
    @Getter
    private double y;
    @Getter
    private double z;
    private final boolean assigned;

    public String asVectorString() {
        return String.format("[%s,%s,%s]",x,y,z);
    }

    public String asPositionString() {
        return String.format("(%s,%s,%s)",x,y,z);
    }


    public Position(String name) {
        this.assigned = false;
        this.name = name;
    }

    public Position(String name, double x, double y, double z) {
        this.assigned = true;
        this.name = name;
        this.x = x;
        this.y = y;
        this.z = z;
    }

    @Override
    public String name() {
        return name;
    }

    @Override
    public VariableType type() {
        return VariableType.POSITION;
    }

    @Override
    public boolean hasValue() {
        return assigned;
    }

    @Override
    public Object[] getValue() {
        return new Object[]{x, y, z};
    }
}
