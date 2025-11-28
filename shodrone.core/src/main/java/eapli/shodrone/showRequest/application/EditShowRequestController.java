package eapli.shodrone.showRequest.application;

import eapli.framework.application.UseCaseController;
import eapli.shodrone.customer.domain.Address;
import eapli.shodrone.customer.domain.Entities.Customer;
import eapli.shodrone.customer.domain.VatNumber;
import eapli.shodrone.shared.domain.Date;
import eapli.shodrone.shared.domain.Description;
import eapli.shodrone.showRequest.domain.Duration;
import eapli.shodrone.showRequest.domain.NumberOfDrones;
import eapli.shodrone.showRequest.domain.ShowRequest;
import eapli.shodrone.showRequest.repositories.ShowRequestRepository;

import java.util.Optional;
import java.util.UUID;

@UseCaseController
public class EditShowRequestController {

    private final EditShowRequest service;

    public EditShowRequestController(final ShowRequestRepository showRequestRepository) {
        this.service = new EditShowRequest(showRequestRepository);
    }

    public Optional<ShowRequest> findById(UUID id) {
        return service.findById(id);
    }

    public ShowRequest editShowRequest(ShowRequest request,
                                       Duration duration,
                                       NumberOfDrones numberOfDrones,
                                       Description description,
                                       Address address,
                                       Customer customer,
                                       Date dataTime) {
        return service.editShowRequest(request, duration, numberOfDrones, description, address, customer, dataTime);
    }
}
