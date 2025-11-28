package eapli.shodrone.dsl.lang.proposal;

import eapli.shodrone.droneModel.domain.DroneModel;
import eapli.shodrone.dsl.autogen.proposal.ShowProposalEvalBaseListener;
import eapli.shodrone.dsl.autogen.proposal.ShowProposalEvalParser;
import eapli.shodrone.dsl.lang.figure.DSLException;
import eapli.shodrone.figures.domain.FigureID;
import eapli.shodrone.showProposal.domain.ShowProposal;
import lombok.AllArgsConstructor;
import org.antlr.v4.runtime.TokenStreamRewriter;

import java.util.Map;
import java.util.Set;

@AllArgsConstructor
public class EmailGeneratorListener extends ShowProposalEvalBaseListener {

    private static Set<String> BYPASS_SET = Set.of("model", "quantity", "position in show", "figure name");
    private TokenStreamRewriter rewriter;
    private Map<String, String> substitutionMap;
    private ShowProposal proposal;

    @Override
    public void enterAttribute(ShowProposalEvalParser.AttributeContext ctx) {
        String name = ctx.ATTRIBUTE().getText().replace("[", "").replace("]", "").toLowerCase();
        if (BYPASS_SET.contains(name)) {
            return;
        }
        if (!substitutionMap.containsKey(name)) {
            throw new DSLException("Missing substitution context!", ctx.ATTRIBUTE().getSymbol().getLine(), ctx.ATTRIBUTE().getSymbol().getCharPositionInLine());        }
        rewriter.replace(ctx.getStart(), ctx.getStop(), substitutionMap.get(name));
        super.enterAttribute(ctx);
    }

    @Override
    public void enterFigure(ShowProposalEvalParser.FigureContext ctx) {
        rewriter.replace(ctx.getStart(), ctx.getStop(), "");
    }

    @Override
    public void enterDrone(ShowProposalEvalParser.DroneContext ctx) {
        rewriter.replace(ctx.getStart(), ctx.getStop(), "");
    }

    @Override
    public void enterFigureList(ShowProposalEvalParser.FigureListContext ctx) {
        StringBuilder sb = new StringBuilder();
        int index = 1;
        for (FigureID figure : proposal.getFigures()) {
            sb.append(index).append(" - ").append(figure.getName()).append("\n");
            index++;
        }
        rewriter.replace(ctx.getStart(), ctx.getStop(), sb.toString());
    }

    @Override
    public void enterDroneList(ShowProposalEvalParser.DroneListContext ctx) {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<DroneModel, Integer> entry : proposal.getDroneModels().entrySet()) {
            sb.append(entry.getKey().getName().getName()).append(" - ").append(entry.getValue() + " units").append("\n");
        }
        rewriter.replace(ctx.getStart(), ctx.getStop(), sb.toString());
    }
}
