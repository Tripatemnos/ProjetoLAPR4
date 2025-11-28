package eapli.shodrone.dsl.lang.proposal;

import eapli.shodrone.dsl.autogen.proposal.ShowProposalEvalBaseVisitor;
import eapli.shodrone.dsl.autogen.proposal.ShowProposalEvalParser;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class CoverageVisitor extends ShowProposalEvalBaseVisitor<Void> {
    private static Set<String> BYPASS_SET = Set.of("model", "quantity", "position in show", "figure name");

    private Map<String, String> substitutions;

    private Set<String> required = new HashSet<>();

    public CoverageVisitor(Map<String, String> substitutions) {
        this.substitutions = new HashMap<>();
        for (Map.Entry<String, String> entry : substitutions.entrySet()) {
            this.substitutions.put(entry.getKey().toLowerCase(), entry.getValue());
        }
    }

    @Override
    public Void visitAttribute(ShowProposalEvalParser.AttributeContext ctx) {
        String name = ctx.ATTRIBUTE().getText().replace("[","").replace("]","").toLowerCase();
        if (BYPASS_SET.contains(name)){
            return null;
        }
        required.add(name);
        return null;
    }


    public void validate() {
        System.out.println("=== Substitutions ===");
        for (String entry : required) {
            System.out.printf("%s %s%n", entry, substitutions.containsKey(entry) ? "✅" : "❌");
        }
    }

    

}
