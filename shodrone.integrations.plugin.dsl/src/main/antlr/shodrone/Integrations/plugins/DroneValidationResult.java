package shodrone.Integrations.plugins;

import java.util.List;

public class DroneValidationResult {
    private final boolean valid;
    private final List<String> errors;

    public DroneValidationResult(boolean valid, List<String> errors) {
        this.valid = valid;
        this.errors = errors;
    }

    public boolean isValid() {
        return valid;
    }

    public List<String> getErrors() {
        return errors;
    }
}