package eapli.shodrone.dsl.lang.figure;

public class DSLException extends RuntimeException {

    private int line;
    private int charPosition;

    private static String formatMessage(String message, int line, int charPosition) {
        return String.format("Error at %d:%d! %s", line, charPosition,message);
    }

    public DSLException(int line, int charPosition) {
        super(formatMessage("",line,charPosition));
        this.line = line;
        this.charPosition = charPosition;
    }

    public DSLException(String message, int line, int charPosition) {
        super(formatMessage(message,line,charPosition));
        this.line = line;
        this.charPosition = charPosition;
    }

    public DSLException(String message, Throwable cause, int line, int charPosition) {
        super(formatMessage(message,line,charPosition), cause);
        this.line = line;
        this.charPosition = charPosition;
    }

    public DSLException(Throwable cause, int line, int charPosition) {
        super(formatMessage("",line,charPosition),cause);
        this.line = line;
        this.charPosition = charPosition;
    }

    protected DSLException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace, int line, int charPosition) {
        super(formatMessage(message,line,charPosition), cause, enableSuppression, writableStackTrace);
        this.line = line;
        this.charPosition = charPosition;
    }
}
