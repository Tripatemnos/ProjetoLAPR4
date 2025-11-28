package eapli.shodrone.customerbooking.csvprotocol.server;

import eapli.shodrone.customerbooking.application.CustomerAppController;
import eapli.shodrone.showProposal.dto.ShowDetailsDTO;

public class GetShowDetailsRequest extends CustomerAppRequest {
    public GetShowDetailsRequest(final CustomerAppController controller, final String inputRequest) {
        super(controller, inputRequest);
    }

    @Override
    public String execute() {
        String[] parts = request.split(";");
        if (parts.length < 2) {
            return buildBadRequest("Missing showId");
        }
        String showId = parts[1];
        ShowDetailsDTO details = controller.getShowDetails(showId);
        if (details == null) {
            return "INFO;Show not found";
        }
        return details.toCsv() + "\n";
    }
}

