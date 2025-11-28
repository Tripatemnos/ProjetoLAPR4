package eapli.shodrone.dsl.lang.figure.concept;

public interface Variable {

    String name();

    VariableType type();

    boolean hasValue();

    Object[] getValue();

}
