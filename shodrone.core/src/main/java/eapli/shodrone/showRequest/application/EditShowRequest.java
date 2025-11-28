package eapli.shodrone.showRequest.application;

import eapli.shodrone.customer.domain.Address;
import eapli.shodrone.customer.domain.Entities.Customer;
import eapli.shodrone.customer.domain.VatNumber;
import eapli.shodrone.shared.domain.Date;
import eapli.shodrone.shared.domain.Description;
import eapli.shodrone.shared.domain.Date;
import eapli.shodrone.showRequest.domain.Duration;
import eapli.shodrone.showRequest.domain.NumberOfDrones;
import eapli.shodrone.showRequest.domain.ShowRequest;
import eapli.shodrone.showRequest.repositories.ShowRequestRepository;

import java.util.Optional;
import java.util.UUID;

public class EditShowRequest {

    private final ShowRequestRepository showRequestRepository;

    public EditShowRequest(final ShowRequestRepository showRequestRepository) {
        this.showRequestRepository = showRequestRepository;
    }

    public Optional<ShowRequest> findById(UUID id) {
        return showRequestRepository.ofIdentity(id);
    }

    public ShowRequest editShowRequest(ShowRequest showRequest,
                                       Duration duration,
                                       NumberOfDrones numberOfDrones,
                                       Description description,
                                       Address address,
                                       Customer customer,
                                       Date dataTime) {

        showRequest.setDuration(duration);
        showRequest.setNumberOfDrones(numberOfDrones);
        showRequest.setDescription(description);
        showRequest.setAddress(address);
        showRequest.setCustomer(customer);
        showRequest.setDataTime(dataTime);

        return showRequestRepository.save(showRequest);
    }
}
