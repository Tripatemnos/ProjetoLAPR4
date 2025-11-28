package eapli.shodrone.customerbooking.csvprotocol.server;

import eapli.shodrone.customerbooking.application.CustomerAppController;

public class AcceptRejectProposalRequest extends CustomerAppRequest {
    public AcceptRejectProposalRequest(final CustomerAppController controller, final String inputRequest) {
        super(controller, inputRequest);
    }

    @Override
    public String execute() {
        String[] parts = request.split(";", 4);
        if (parts.length < 3) {
            return buildBadRequest("Missing parameters");
        }
        String proposalId = parts[1];
        String action = parts[2];
        String feedback = parts.length > 3 ? parts[3] : null;
        boolean accepted = "accept".equalsIgnoreCase(action);
        try {
            controller.acceptOrRejectProposal(proposalId, accepted, feedback);
            return "OK;Proposal " + (accepted ? "accepted" : "rejected") + ".";
        } catch (Exception e) {
            return buildServerError(e.getMessage());
        }
    }
}

