package eapli.shodrone.dsl.lang.figure.concept.method;

import lombok.AllArgsConstructor;
import eapli.shodrone.dsl.lang.figure.concept.Method;
import eapli.shodrone.dsl.lang.figure.concept.primitive.Distance;
import eapli.shodrone.dsl.lang.figure.concept.primitive.Position;
import eapli.shodrone.dsl.lang.figure.concept.primitive.Velocity;

@AllArgsConstructor
public class MoveMethod implements Method {
    private Position vector;
    private Distance distance;
    private Velocity velocity;

    @Override
    public String name() {
        return String.format("move [%s,%s,%s] about %s with %s drn/t", vector.getX(), vector.getY(), vector.getZ(), distance, velocity);
    }
}
