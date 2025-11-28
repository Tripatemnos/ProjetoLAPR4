package eapli.shodrone.dsl.lang.figure.concept.method;

import lombok.AllArgsConstructor;
import eapli.shodrone.dsl.lang.figure.concept.Method;
import eapli.shodrone.dsl.lang.figure.concept.primitive.Distance;
import eapli.shodrone.dsl.lang.figure.concept.primitive.Position;
import eapli.shodrone.dsl.lang.figure.concept.primitive.Velocity;

@AllArgsConstructor
public class RotateMethod implements Method {
    private Position reference;
    private Position referenceAxis;
    private Distance angle;
    private Velocity angularVelocity;

    private String rotationDirection() {
        if (angle.asDouble() > 0) {
            return "Clockwise";
        }
        return "Counter-Clockwise";
    }


    @Override
    public String name() {
        return String.format("rotate %s in %s, referencing %s with %sπ at %s rad/s",
                rotationDirection(),
                referenceAxis.asVectorString(),
                reference.asPositionString(),
                Math.abs(angle.asDouble() / Math.PI),
                angularVelocity.velocity()
        );
    }
}
