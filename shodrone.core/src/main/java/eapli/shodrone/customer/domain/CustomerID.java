package eapli.shodrone.customer.domain;

import jakarta.persistence.Embeddable;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.UUID;

@AllArgsConstructor(access = AccessLevel.PRIVATE)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Embeddable
@ToString
public class CustomerID {

    private UUID id;

    public static CustomerID of(String id) {
        return new CustomerID(UUID.fromString(id));
    }

    public static CustomerID newId() {
        return new CustomerID(UUID.randomUUID());
    }

    public String asString() {
        return id.toString();
    }

}

