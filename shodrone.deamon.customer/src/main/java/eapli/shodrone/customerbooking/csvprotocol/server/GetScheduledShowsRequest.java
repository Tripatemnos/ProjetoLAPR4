package eapli.shodrone.customerbooking.csvprotocol.server;

import eapli.shodrone.customerbooking.application.CustomerAppController;
import eapli.shodrone.showProposal.dto.ShowProposalDTO;
import java.util.List;
import java.util.stream.Collectors;

public class GetScheduledShowsRequest extends CustomerAppRequest {
    public GetScheduledShowsRequest(final CustomerAppController controller, final String inputRequest) {
        super(controller, inputRequest);
    }

    @Override
    public String execute() {
        String[] parts = request.split(";");
        if (parts.length < 2) {
            return buildBadRequest("Missing customerId");
        }
        String customerId = parts[1];
        List<ShowProposalDTO> shows = controller.getScheduledShowsForCustomer(customerId);
        if (shows == null || shows.isEmpty()) {
            return "INFO;No scheduled shows found";
        }
        return shows.stream()
                .map(ShowProposalDTO::toCsv)
                .collect(Collectors.joining("\n")) + "\n";
    }
}

