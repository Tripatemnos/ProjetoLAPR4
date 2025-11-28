package eapli.shodrone.showRequest.repositories;

import eapli.framework.domain.repositories.DomainRepository;
import eapli.shodrone.customer.domain.Entities.Customer;
import eapli.shodrone.shared.domain.Name;
import eapli.shodrone.showRequest.domain.ShowRequest;

import java.util.Optional;
import java.util.UUID;

/**
 * Interface de repositório para gerir entidades ShowRequest.
 * Fornece métodos para consultar e recuperar pedidos de espetáculo.
 */
public interface ShowRequestRepository extends DomainRepository<UUID, ShowRequest> {

    /**
     * Procura um ShowRequest pelo seu identificador único.
     *
     * @param showRequestId O UUID do pedido de espetáculo.
     * @return Um Optional contendo o ShowRequest se encontrado, ou vazio caso contrário.
     */
    Optional<ShowRequest> findById(UUID showRequestId);

    /**
     * Procura um ShowRequest pelo seu nome.
     *
     * @param name O nome do pedido de espetáculo.
     * @return Um Optional contendo o ShowRequest se encontrado, ou vazio caso contrário.
     */
    Optional<ShowRequest> findByName(Name name);

    /**
     * Obtém todos os ShowRequests associados a um determinado cliente.
     *
     * @param customer O cliente.
     * @return Um Iterable de ShowRequests do cliente.
     */
    Iterable<ShowRequest> findByCustomer(Customer customer);

    /**
     * Guarda ou atualiza um ShowRequest.
     *
     * @param showRequest O pedido de espetáculo a guardar.
     * @return O ShowRequest guardado.
     */
    ShowRequest save(ShowRequest showRequest);
}