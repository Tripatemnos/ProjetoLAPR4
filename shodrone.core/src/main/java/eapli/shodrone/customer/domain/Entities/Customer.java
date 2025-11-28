package eapli.shodrone.customer.domain.Entities;

import eapli.framework.domain.model.AggregateRoot;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import eapli.shodrone.customer.domain.Address;
import eapli.shodrone.customer.domain.CustomerStatus;
import eapli.shodrone.customer.domain.VatNumber;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "customer")
public class Customer implements AggregateRoot<UUID> {

    @Id
    @GeneratedValue
    private UUID customerId;

    @Embedded
    @AttributeOverride(name = "vat_number", column = @Column(name = "vat_number", unique = true, nullable = false))
    private VatNumber vatNumber;

    @Column(name = "customer_status")
    @Enumerated(EnumType.STRING)
    private CustomerStatus customerStatus;

    @Embedded
    @Column(name = "customer_address")
    private Address address;


    @Column(name = "company_name", nullable = false)
    private String companyName;

    @Column(name = "phone_number", unique = true, nullable = false)
    private String phoneNumber;

    @OneToMany(mappedBy = "customer", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<CustomerRepresentative> representatives = new ArrayList<>();

    @OneToOne()
    private SystemUser systemUser;


    public static Customer create(
            VatNumber vatNumber,
            String companyName,
            CustomerStatus status,
            Address address,
            String phoneNumber,
            SystemUser systemUser
    ) {
        if (vatNumber == null) throw new IllegalArgumentException("VAT number obrigatório");
        if (status == null) throw new IllegalArgumentException("Status obrigatório");
        if (address == null) throw new IllegalArgumentException("Endereço obrigatório");
        if (phoneNumber == null || phoneNumber.isBlank()) throw new IllegalArgumentException("Telefone obrigatório");
        if (systemUser == null) throw new IllegalArgumentException("Utilizador obrigatório");
        if (companyName == null || companyName.isBlank()) throw new IllegalArgumentException("Company name obrigatório");

        return Customer.builder()
                .vatNumber(vatNumber)
                .companyName(companyName)
                .customerStatus(status)
                .address(address)
                .phoneNumber(phoneNumber)
                .systemUser(systemUser)
                .representatives(new ArrayList<>())
                .build();
    }

    @Override
    public UUID identity() {
        return customerId;
    }

    @Override
    public boolean sameAs(Object other) {
        if (this == other) return true;
        if (other == null || getClass() != other.getClass()) return false;
        Customer customer = (Customer) other;
        return Objects.equals(customerId, customer.customerId) &&
                Objects.equals(vatNumber, customer.vatNumber) &&
                customerStatus == customer.customerStatus &&
                Objects.equals(address, customer.address);
    }

    public void addRepresentative(CustomerRepresentative representative) {
        representative.setCustomer(this);
        this.representatives.add(representative);
    }
}