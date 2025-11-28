package eapli.shodrone.figures.domain;

import jakarta.persistence.Embeddable;

import java.time.LocalDate;
import java.util.UUID;

@Embeddable
public class Exclusivity {
    private final boolean exclusive;
    private final UUID customerId;
    private final LocalDate startDate;
    private final LocalDate endDate;

    protected Exclusivity() {
        this.exclusive = false;
        this.customerId = null;
        this.startDate = null;
        this.endDate = null;
    }

    private Exclusivity(boolean exclusive, UUID customerId, LocalDate startDate, LocalDate endDate) {
        this.exclusive = exclusive;
        this.customerId = customerId;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public static Exclusivity publicFigure() {
        return new Exclusivity(false, null, null, null);
    }

    public static Exclusivity exclusiveTo(UUID customerId, LocalDate start, LocalDate end) {
        if (customerId == null || start == null || end == null || end.isBefore(start)) {
            throw new IllegalArgumentException("Dados inválidos para exclusividade");
        }
        return new Exclusivity(true, customerId, start, end);
    }


}
