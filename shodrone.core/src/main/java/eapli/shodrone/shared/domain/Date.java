package eapli.shodrone.shared.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.*;

import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.Objects;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Date {
    private static final SimpleDateFormat ISO_DATE_FORMAT = new SimpleDateFormat("dd/MM/yyyy");
    private static final SimpleDateFormat ISO_TIME_FORMAT = new SimpleDateFormat("HH:mm");
    @Column(name = "date1", nullable = false)
    private LocalDateTime startingDate;

    public static Date of(LocalDateTime startingDate) {
        if (startingDate == null)
            throw new IllegalArgumentException("Date is required");
        if (startingDate.isAfter(LocalDateTime.now()))
            throw new IllegalArgumentException("Date cannot be in the future");
        return new Date(startingDate);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Date that = (Date) o;
        return Objects.equals(startingDate, that.startingDate);
    }

    @Override
    public int hashCode() {
        return Objects.hash(startingDate);
    }

    public String asISODate(){
        return ISO_DATE_FORMAT.format(new java.util.Date(startingDate.toInstant(java.time.ZoneOffset.UTC).toEpochMilli()));
    }

    public String asISOTime(){
        return ISO_TIME_FORMAT.format(new java.util.Date(startingDate.toInstant(java.time.ZoneOffset.UTC).toEpochMilli()));
    }
}