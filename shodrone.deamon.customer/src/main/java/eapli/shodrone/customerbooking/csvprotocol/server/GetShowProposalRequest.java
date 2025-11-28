package eapli.shodrone.customerbooking.csvprotocol.server;

import eapli.shodrone.customerbooking.application.CustomerAppController;
import eapli.shodrone.showProposal.dto.ShowProposalDTO;
import java.util.List;
import java.util.stream.Collectors;

public class GetShowProposalRequest extends CustomerAppRequest {

    public GetShowProposalRequest(final CustomerAppController controller, final String inputRequest) {
        super(controller, inputRequest);
    }

    @Override
    public String execute() {
        String[] parts = request.split(";");
        if (parts.length < 2) {
            return "ERROR;Missing customerId";
        }
        String customerId = parts[1];
        List<ShowProposalDTO> proposals = controller.getShowProposalsForCustomer(customerId);
        if (proposals == null || proposals.isEmpty()) {
            return "INFO;No proposals found";
        }
        return proposals.stream()
                .map(ShowProposalDTO::toCsv)
                .collect(Collectors.joining("\n")) + "\n";
    }
}
