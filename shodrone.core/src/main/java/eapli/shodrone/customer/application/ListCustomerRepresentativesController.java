package eapli.shodrone.customer.application;

import eapli.shodrone.customer.domain.Entities.Customer;
import eapli.shodrone.customer.domain.Entities.CustomerRepresentative;
import eapli.shodrone.customer.domain.RepresentativeStatus;
import eapli.shodrone.customer.repositories.CustomerRepository;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * Controller responsável por listar clientes e seus representantes ativos.
 * Aplica boas práticas de nomenclatura, documentação e organização.
 */
public class ListCustomerRepresentativesController {

    private final CustomerRepository customerRepository;

    /**
     * Injeta o repositório de clientes.
     * @param customerRepository repositório de clientes
     */
    public ListCustomerRepresentativesController(final CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    /**
     * Retorna todos os clientes cadastrados.
     * @return Iterable de clientes
     */
    public Iterable<Customer> allCustomers() {
        return customerRepository.findAll();
    }

    /**
     * Retorna todos os representantes ativos de um cliente.
     * @param customerId UUID do cliente
     * @return Lista de representantes ativos
     * @throws IllegalArgumentException se o cliente não for encontrado
     */
    public List<CustomerRepresentative> activeRepresentativesOfCustomer(final UUID customerId) {
        final Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new IllegalArgumentException("Cliente não encontrado"));
        return customer.getRepresentatives().stream()
                .filter(rep -> rep.getSystemUser() != null && rep.getSystemUser().isActive())
                .collect(Collectors.toList());
    }
}
