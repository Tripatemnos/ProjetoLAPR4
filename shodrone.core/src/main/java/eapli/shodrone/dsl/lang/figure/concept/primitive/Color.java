package eapli.shodrone.dsl.lang.figure.concept.primitive;


import eapli.shodrone.dsl.lang.figure.concept.Variable;
import eapli.shodrone.dsl.lang.figure.concept.VariableType;

public enum Color implements Variable {
    NO_COLOR(((byte) 0)),
    BLUE(((byte) 1)),
    GREEN(((byte) 2)),
    RED(((byte) 4)),
    YELLOW((byte) (BLUE.code | GREEN.code)),
    MAGENTA(((byte) (RED.code | BLUE.code))),
    CYAN(((byte) (GREEN.code | BLUE.code))),
    WHITE(((byte) 7));

    private byte code;

    Color(byte code) {
        this.code = code;
    }


    public Color add(Color other) {
        byte sum = (byte) (code + other.code);
        for (Color value : values()) {
            if (value.code == sum) {
                return value;
            }
        }
        return WHITE;
    }

    public Color subtract(Color other) {
        byte result = ((byte) (code & (-other.code)));
        for (Color value : values()) {
            if (value.code == result) {
                return value;
            }
        }
        return NO_COLOR;
    }

    public Color multiply(Color other) {
        return WHITE;
    }

    public Color divide(Color other) {
        return NO_COLOR;
    }

    public Color negate() {
        byte result = ((byte) (-code & WHITE.code));
        for (Color value : values()) {
            if (value.code == result) {
                return value;
            }
        }
        return NO_COLOR;
    }

    public Color inc() {
        if (this == WHITE) return WHITE;
        return values()[ordinal() + 1];
    }

    public Color dec() {
        if (this == NO_COLOR) return NO_COLOR;
        return values()[ordinal() - 1];
    }


    @Override
    public VariableType type() {
        return VariableType.COLOR;
    }

    @Override
    public boolean hasValue() {
        return true;
    }

    @Override
    public Object[] getValue() {
        return new Object[]{this.code};
    }
}
