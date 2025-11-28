package eapli.shodrone.dsl.lang.figure.concept.shape;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;
import eapli.shodrone.dsl.lang.figure.concept.Shape;
import eapli.shodrone.dsl.lang.figure.concept.Variable;
import eapli.shodrone.dsl.lang.figure.concept.VariableType;
import eapli.shodrone.dsl.lang.figure.concept.primitive.Distance;
import eapli.shodrone.dsl.lang.figure.concept.primitive.DroneType;
import eapli.shodrone.dsl.lang.figure.concept.primitive.Position;

@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@ToString
public class Circle implements Variable, Shape {
    @EqualsAndHashCode.Include
    private final String name;
    private final boolean assigned;
    @Getter
    private Position origin;
    @Getter
    private Distance radius;
    @Getter
    private DroneType droneType;


    public Circle(String name) {
        this.name = name;
        this.assigned = false;
    }

    public Circle(String name, Position origin, Distance radius, DroneType droneType) {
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
        return VariableType.CIRCLE;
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
        return (int) Math.floor(Math.PI * radius.asDouble() * radius.asDouble());
    }
}
