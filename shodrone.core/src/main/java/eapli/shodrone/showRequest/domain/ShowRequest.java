package eapli.shodrone.showRequest.domain;

import eapli.framework.domain.model.AggregateRoot;
import eapli.shodrone.customer.domain.Address;
import eapli.shodrone.customer.domain.Entities.Customer;
import eapli.shodrone.customer.domain.VatNumber;
import eapli.shodrone.shared.domain.Date;
import eapli.shodrone.shared.domain.Description;
import eapli.shodrone.shared.domain.Date;
import eapli.shodrone.shared.domain.Name;
import jakarta.persistence.*;
import lombok.*;
import java.util.Objects;
import java.util.UUID;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "show_request")
public class ShowRequest implements AggregateRoot<UUID> {

    @Id
    @GeneratedValue
    private UUID showRequestId;

    @Embedded
    @Column(name = "Name", nullable = false)
    private Name name;

    @Embedded
    @Column(name = "duration", nullable = false)
    private Duration duration;

    @Embedded
    @Column(name = "number_of_drones", nullable = false)
    private NumberOfDrones numberOfDrones;

    @Embedded
    @Column(name = "data_time", nullable = false)
    private Date dataTime;

    @Embedded
    @Column(name = "description", nullable = false)
    private Description description;

    @Embedded
    @Column(name = "address", nullable = false)
    private Address address;

    @ManyToOne(fetch = FetchType.LAZY)
    private Customer customer;

    public static ShowRequest create(Name name, Duration duration, NumberOfDrones numberOfDrones,
                                       Date dataTime, Description description, Address address, Customer customer) {
        if (name == null || duration == null || numberOfDrones == null || dataTime == null || description == null || address == null || customer == null) {
            throw new IllegalArgumentException("All fields are required");
        }
        return ShowRequest.builder()
                .name(name)
                .duration(duration)
                .numberOfDrones(numberOfDrones)
                .dataTime(dataTime)
                .description(description)
                .address(address)
                .customer(customer)
                .build();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ShowRequest that = (ShowRequest) o;
        return Objects.equals(showRequestId, that.showRequestId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(showRequestId);
    }

    @Override
    public boolean sameAs(Object other) {
        return false;
    }

    @Override
    public UUID identity() {
        return null;
    }
}