package eapli.shodrone.dsl.lang.figure.concept;

import lombok.ToString;

public interface Shape {

    @ToString.Include
    int droneCount();

}
