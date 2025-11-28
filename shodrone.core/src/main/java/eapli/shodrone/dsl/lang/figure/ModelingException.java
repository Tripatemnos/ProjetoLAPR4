package eapli.shodrone.dsl.lang.figure;

public class ModelingException extends Exception {

    public ModelingException() {
    }

    public ModelingException(String message) {
        super(message);
    }

    public ModelingException(String message, Throwable cause) {
        super(message, cause);
    }

    public ModelingException(Throwable cause) {
        super(cause);
    }

    protected ModelingException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
