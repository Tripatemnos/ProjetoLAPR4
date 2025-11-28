package eapli.shodrone.dsl.lang.figure.concept.method;

import lombok.AllArgsConstructor;
import eapli.shodrone.dsl.lang.figure.concept.Method;

@AllArgsConstructor
public class PauseMethod implements Method {
    @Override
    public String name() {
        return "pause";
    }

    private double time;
}
