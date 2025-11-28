package eapli.shodrone.infrastructure.bootstrapers.demo;

import eapli.shodrone.customer.domain.Address;
import eapli.shodrone.customer.domain.Entities.Customer;
import eapli.shodrone.customer.repositories.CustomerRepository;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import eapli.shodrone.showProposal.domain.ProposalStatus;
import eapli.shodrone.showProposal.domain.ShowProposal;
import eapli.shodrone.showProposal.repositories.ShowProposalRepository;
import eapli.shodrone.shared.domain.Date;
import eapli.shodrone.shared.domain.Description;
import eapli.shodrone.shared.domain.Name;
import eapli.shodrone.showRequest.domain.Duration;
import eapli.shodrone.showRequest.domain.NumberOfDrones;
import eapli.shodrone.showRequest.domain.ShowRequest;
import eapli.shodrone.showRequest.repositories.ShowRequestRepository;

import java.time.LocalDateTime;
import java.util.UUID;

public class ProposalBootstrapper {

    public void execute() {
        ShowProposalRepository proposalRepo = PersistenceContext.repositories().showProposalRepository();
        CustomerRepository customerRepo = PersistenceContext.repositories().customerRepository();
        ShowRequestRepository showRequestRepo = PersistenceContext.repositories().showRequestRepository();

        Customer customer = customerRepo.findAll().iterator().hasNext()
                ? customerRepo.findAll().iterator().next()
                : null;
        if (customer == null) {
            System.out.println("Nenhum cliente demo encontrado. Crie clientes antes de executar este bootstrapper.");
            return;
        }

        ShowRequest showRequest = showRequestRepo.findAll().iterator().hasNext()
                ? showRequestRepo.findAll().iterator().next()
                : null;
        if (showRequest == null) {
            System.out.println("Nenhum ShowRequest demo encontrado. Crie ShowRequests antes de executar este bootstrapper.");
            return;
        }

        ShowProposal proposal1 = ShowProposal.builder()
                .showProposalId(UUID.randomUUID())
                .name(new Name("Demo Proposal 1"))
                .showRequest(showRequest)
                .duration(new Duration(15, 0))
                .numberOfDrones(new NumberOfDrones(3))
                .dateTime(new Date(LocalDateTime.now()))
                .description(new Description("Proposta de demonstração 1"))
                .address(new Address("Rua Demo", "Cidade Demo", "1234-567"))
                .customer(customer)
                .proposalStatus(ProposalStatus.DRAFT)
                .build();

        ShowProposal proposal2 = ShowProposal.builder()
                .showProposalId(UUID.randomUUID())
                .name(new Name("Demo Proposal 2"))
                .showRequest(showRequest)
                .duration(new Duration(20, 0))
                .numberOfDrones(new NumberOfDrones(5))
                .dateTime(new Date(LocalDateTime.now()))
                .description(new Description("Proposta de demonstração 2"))
                .address(new Address("Avenida Demo", "Cidade Demo", "7654-321"))
                .customer(customer)
                .proposalStatus(ProposalStatus.SIMULATED)
                .build();

        proposalRepo.save(proposal1);
        proposalRepo.save(proposal2);

        System.out.println("Propostas demo criadas com sucesso.");
    }
}