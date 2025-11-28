package eapli.shodrone.showRequest.application;

import eapli.shodrone.customer.domain.Address;
import eapli.shodrone.customer.domain.Entities.Customer;
import eapli.shodrone.customer.domain.VatNumber;
import eapli.shodrone.shared.domain.Date;
import eapli.shodrone.shared.domain.Description;
import eapli.shodrone.showRequest.domain.ShowRequest;
import eapli.shodrone.showRequest.domain.NumberOfDrones;
import eapli.shodrone.showRequest.domain.Duration;
import eapli.shodrone.showRequest.repositories.ShowRequestRepository;

import java.util.UUID;

public class CreateShowRequest {

    private final ShowRequestRepository showRequestRepository;

    public CreateShowRequest(final ShowRequestRepository showRequestRepository) {
        this.showRequestRepository = showRequestRepository;
    }

    public ShowRequest create(final Duration duration,
                              final NumberOfDrones numberOfDrones,
                              final Description description,
                              final Address address,
                              final Customer customer,
                              final Date dataTime) {

        final ShowRequest showRequest = ShowRequest.builder()
                .showRequestId(UUID.randomUUID())
                .duration(duration)
                .numberOfDrones(numberOfDrones)
                .description(description)
                .address(address)
                .customer(customer)
                .dataTime(dataTime)
                .build();

        return showRequestRepository.save(showRequest);
    }
}
