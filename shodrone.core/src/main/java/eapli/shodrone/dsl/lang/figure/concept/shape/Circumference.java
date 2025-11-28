package eapli.shodrone.dsl.lang.figure.concept.shape;

import lombok.EqualsAndHashCode;
import lombok.ToString;
import eapli.shodrone.dsl.lang.figure.concept.Shape;
import eapli.shodrone.dsl.lang.figure.concept.Variable;
import eapli.shodrone.dsl.lang.figure.concept.VariableType;
import eapli.shodrone.dsl.lang.figure.concept.primitive.Distance;
import eapli.shodrone.dsl.lang.figure.concept.primitive.DroneType;
import eapli.shodrone.dsl.lang.figure.concept.primitive.Position;

@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@ToString
public class Circumference implements Variable, Shape {
    @EqualsAndHashCode.Include
    private final String name;
    private final boolean assigned;
    private Position origin;
    private Distance radius;
    private DroneType droneType;

    public Circumference(String name) {
        this.name = name;
        this.assigned = false;
    }

    public Circumference(String name, Position origin, Distance radius, DroneType droneType) {
        this.name = name;
        this.origin = origin;
        this.radius = radius;
        this.droneType = droneType;
        this.assigned = true;
    }

    @Override
    public String name() {
        return name;
    }

    @Override
    public VariableType type() {
        return VariableType.CIRCUMFERENCE;
    }

    @Override
    public boolean hasValue() {
        return assigned;
    }

    @Override
    public Object[] getValue() {
        return new Object[]{origin, radius, droneType};
    }

    @Override
    public int droneCount() {
        return (int) Math.floor(Math.PI * radius.asDouble() * 2);
    }
}
