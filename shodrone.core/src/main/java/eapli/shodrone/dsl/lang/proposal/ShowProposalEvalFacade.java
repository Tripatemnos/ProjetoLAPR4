package eapli.shodrone.dsl.lang.proposal;

import eapli.shodrone.customer.domain.Address;
import eapli.shodrone.customer.domain.CustomerStatus;
import eapli.shodrone.customer.domain.Entities.Customer;
import eapli.shodrone.customer.domain.VatNumber;
import eapli.shodrone.droneModel.domain.DroneModel;
import eapli.shodrone.dsl.autogen.proposal.ShowProposalEvalLexer;
import eapli.shodrone.dsl.autogen.proposal.ShowProposalEvalParser;
import eapli.shodrone.dsl.lang.figure.DSLException;
import eapli.shodrone.dsl.lang.figure.ModelingException;
import eapli.shodrone.figures.domain.FigureID;
import eapli.shodrone.shared.domain.Name;
import eapli.shodrone.showProposal.domain.PreviewVideo;
import eapli.shodrone.showProposal.domain.ProposalStatus;
import eapli.shodrone.showProposal.domain.ShowProposal;
import eapli.shodrone.showRequest.domain.Duration;
import eapli.shodrone.showRequest.domain.NumberOfDrones;
import eapli.shodrone.showRequest.domain.ShowRequest;
import lombok.AllArgsConstructor;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.ParseTreeWalker;

import java.io.IOException;
import java.nio.file.Path;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.*;

@AllArgsConstructor
public class ShowProposalEvalFacade {
    private Path input;
    private ShowProposal showProposal;

    public static void main(String[] args) throws ModelingException, IOException {
        LocalDateTime c = LocalDateTime.now();
        c.plus(100, ChronoUnit.DAYS);


        ShowProposal show = ShowProposal.builder()
                .showProposalId(UUID.randomUUID())
                .showRequest(ShowRequest.builder().build())
                .duration(new Duration(10, 20))
                .name(Name.of("Instituto Superior de Engenharia do Porto"))
                .numberOfDrones(new NumberOfDrones(1000))
                .dateTime(new eapli.shodrone.shared.domain.Date(c))
                .previewVideo(new PreviewVideo("https://www.youtube.com/watch?v=sOnqjkJTMaA&pp=ygUIdGhyaWxsZXI%3D"))
                .address(new Address("Rua do Carmo 420", "Ilha das Cores", "6541-012"))
                .customer(Customer
                        .builder()
                        .vatNumber(new VatNumber("PT123456789"))
                        .customerStatus(CustomerStatus.CREATED)
                        .address(new Address("Rua do Carmo 420", "Ilha das Cores", "6541-012"))
                        .companyName("Instituto Superior de Engenharia do Porto")
                        .build()
                )
                .figures(List.of(
                        FigureID.of("Heart", 0L),
                        FigureID.of("Earth", 0L),
                        FigureID.of("Heart", 0L),
                        FigureID.of("Earth", 0L),
                        FigureID.of("Heart", 0L),
                        FigureID.of("Earth", 0L),
                        FigureID.of("Heart", 0L),
                        FigureID.of("Earth", 0L)
                ))
                .droneModels(Map.of(
                        DroneModel.builder().name(Name.of("Sonic Buster")).build(), 10,
                        DroneModel.builder().name(Name.of("Apache Tomcat")).build(), 100,
                        DroneModel.builder().name(Name.of("F-16")).build(), 50
                ))
                .proposalStatus(ProposalStatus.ACCEPTED)
                .build();

        ShowProposalEvalFacade facade = new ShowProposalEvalFacade(Path.of("shodrone.core/src/main/resources/Template_VIP.txt"), show);
        facade.validate();
        String template = facade.generateEmailContents();
        System.out.println();
        System.out.println("Email:");
        System.out.println();
        System.out.println(template);



    }

    protected Map<String, String> buidSubstitutionMap() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        HashMap<String, String> substitutions = new HashMap<>();
        substitutions.put("Company name".toLowerCase(), showProposal.getCustomer().getCompanyName());
        substitutions.put("Address with postal code and country".toLowerCase(),
                showProposal.getCustomer().getAddress().street() + " , " + showProposal.getAddress().city() + " - " +
                        showProposal.getAddress().zipCode());
        substitutions.put("VAT number".toLowerCase(), showProposal.getCustomer().getVatNumber().number());
        substitutions.put("proposal number".toLowerCase(), showProposal.getShowProposalId().toString());
        substitutions.put("date".toLowerCase(), sdf.format(new Date()));
        substitutions.put("link to show's simulation video".toLowerCase(), showProposal.getPreviewVideo().getVideoUrl());
        substitutions.put("link to show video".toLowerCase(), showProposal.getPreviewVideo().getVideoUrl());
        substitutions.put("valor do seguro".toLowerCase(), "10000€");
        substitutions.put("CRM Manager Name".toLowerCase(), "Rosa Rogério");
        substitutions.put("page break".toLowerCase(), "\n".repeat(30));
        substitutions.put("show proposal number".toLowerCase(), showProposal.getShowProposalId().toString());
        substitutions.put("GPS coordinates of the location".toLowerCase(), "(-45.3336985, 10.2356)");
        substitutions.put("date of the event".toLowerCase(), showProposal.getDateTime().asISODate());
        substitutions.put("time of the event".toLowerCase(), showProposal.getDateTime().asISOTime());
        substitutions.put("duration".toLowerCase(), showProposal.getDuration().getMinutes1() + "." + showProposal.getDuration().getSeconds1());
        substitutions.put("Customer Representative Name".toLowerCase(), "Nevile Longbotom");
        substitutions.put("insurance amount", "10000€");
        return substitutions;
    }


    public void validate() throws IOException, ModelingException {
        try {
            ShowProposalEvalLexer lexer = new ShowProposalEvalLexer(CharStreams.fromPath(input));
            TokenStream tokens = new CommonTokenStream(lexer);
            ShowProposalEvalParser parser = new ShowProposalEvalParser(tokens);
            CoverageVisitor coverageVisitor = new CoverageVisitor(buidSubstitutionMap());
            coverageVisitor.visit(parser.program());
            coverageVisitor.validate();
        } catch (RecognitionException e) {
            throw new ModelingException("Could not validate input!", e);
        }
    }

    /**
     * Validates the content of the template received as a String.
     * @param templateContent Content of the template to validate.
     * @throws IOException If an IO error occurs.
     * @throws ModelingException If validation fails.
     */
    public void validate(String templateContent) throws IOException, ModelingException {
        try {
            ShowProposalEvalLexer lexer = new ShowProposalEvalLexer(CharStreams.fromString(templateContent));
            TokenStream tokens = new CommonTokenStream(lexer);
            ShowProposalEvalParser parser = new ShowProposalEvalParser(tokens);
            CoverageVisitor coverageVisitor = new CoverageVisitor(buidSubstitutionMap());
            coverageVisitor.visit(parser.program());
            coverageVisitor.validate();
        } catch (RecognitionException e) {
            throw new ModelingException("Could not validate input!", e);
        }
    }

    public String generateEmailContents() throws IOException, ModelingException {
        try {
            ShowProposalEvalLexer lexer = new ShowProposalEvalLexer(CharStreams.fromPath(input));
            TokenStream tokens = new CommonTokenStream(lexer);
            TokenStreamRewriter rewriter = new TokenStreamRewriter(tokens);
            ShowProposalEvalParser parser = new ShowProposalEvalParser(tokens);
            EmailGeneratorListener listener = new EmailGeneratorListener(rewriter, buidSubstitutionMap(), showProposal);
            ParseTreeWalker walker = new ParseTreeWalker();
            walker.walk(listener, parser.program());
            return rewriter.getText();
        } catch (RecognitionException | DSLException e) {
            throw new ModelingException("Could not act on input!", e);
        }
    }


}
