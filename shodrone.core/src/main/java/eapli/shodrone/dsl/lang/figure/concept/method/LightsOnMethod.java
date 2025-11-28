package eapli.shodrone.dsl.lang.figure.concept.method;

import lombok.AllArgsConstructor;
import lombok.Getter;
import eapli.shodrone.dsl.lang.figure.concept.Method;
import eapli.shodrone.dsl.lang.figure.concept.primitive.Color;

@AllArgsConstructor
@Getter
public class LightsOnMethod implements Method {

    private Color color;

    @Override
    public String name() {
        return "lightsOn -> to " + color;
    }
}
