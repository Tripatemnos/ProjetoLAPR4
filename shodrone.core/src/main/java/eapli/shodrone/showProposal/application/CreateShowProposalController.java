package eapli.shodrone.showProposal.application;

import eapli.framework.application.UseCaseController;
import eapli.shodrone.customer.domain.Address;
import eapli.shodrone.customer.domain.Entities.Customer;
import eapli.shodrone.droneModel.domain.DroneModel;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import eapli.shodrone.shared.domain.Date;
import eapli.shodrone.shared.domain.Description;
import eapli.shodrone.shared.domain.Name;
import eapli.shodrone.showProposal.domain.PreviewVideo;
import eapli.shodrone.showProposal.domain.ProposalStatus;
import eapli.shodrone.showProposal.domain.ShowProposal;
import eapli.shodrone.showProposal.repositories.ShowProposalRepository;
import eapli.shodrone.showRequest.domain.Duration;
import eapli.shodrone.showRequest.domain.NumberOfDrones;
import eapli.shodrone.showRequest.domain.ShowRequest;
import eapli.shodrone.showRequest.repositories.ShowRequestRepository;

import java.util.ArrayList;
import java.util.Map;


@UseCaseController
public class CreateShowProposalController {


    private ShowProposalRepository showProposalRepository;

    private ShowRequestRepository showRequestRepository;

    public CreateShowProposalController() {
        this.showProposalRepository = PersistenceContext.repositories().showProposalRepository();
    }


    public CreateShowProposalController(ShowProposalRepository showProposalRepository, ShowRequestRepository showRequestRepository) {
        this.showProposalRepository = showProposalRepository;
        this.showRequestRepository = showRequestRepository;
    }

    public ShowProposal addShowProposalFromRequest(Name proposalName, ShowRequest showRequest) {
        if (proposalName == null)
            throw new IllegalArgumentException("Name empty or null");
        if (showRequest == null)
            throw new IllegalArgumentException("ShowRequest empty or null");
        if (showProposalRepository.findByNameProposal(proposalName).isPresent())
            throw new IllegalArgumentException("Name already exists");

        // Copiar campos da ShowRequest
        Duration duration = showRequest.getDuration();
        NumberOfDrones numberOfDrones = showRequest.getNumberOfDrones();
        Date dateTime = showRequest.getDataTime();
        Description description = showRequest.getDescription();
        Address address = showRequest.getAddress();
        Customer customer = showRequest.getCustomer();

        // Campos exclusivos da ShowProposal
        PreviewVideo previewVideo = null;
        Map<DroneModel, Integer> droneModels = null;
        ArrayList figures = new ArrayList<>();
        ProposalStatus proposalStatus = ProposalStatus.DRAFT;

        ShowProposal proposal = ShowProposal.create(
                proposalName,
                showRequest,
                duration,
                numberOfDrones,
                dateTime,
                description,
                previewVideo,
                droneModels,
                address,
                customer,
                proposalStatus,
                figures
        );
        return showProposalRepository.save(proposal);
    }

    public ShowProposal addShowProposalFromRequestName(Name proposalName, Name showRequestName) {
        if (proposalName == null || showRequestName == null)
            throw new IllegalArgumentException("Names cannot be null");
        var showRequestOpt = showRequestRepository.findByName(showRequestName);
        if (showRequestOpt.isEmpty())
            throw new IllegalArgumentException("ShowRequest not found");
        return addShowProposalFromRequest(proposalName, showRequestOpt.get());
    }
}
