package eapli.shodrone.customer.domain.Entities;

import eapli.framework.validations.Preconditions;
import eapli.shodrone.customer.domain.Position;
import eapli.shodrone.customer.domain.RepresentativeStatus;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import jakarta.persistence.*;
import jakarta.transaction.Transactional;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Transactional
@Table(
        name = "customer_representative"

)
public class CustomerRepresentative implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Embedded
    @AttributeOverride(name = "title", column = @Column(name = "position"))
    private Position position;

    @Column(nullable = false)
    private String firstName;

    @Column(nullable = false)
    private String lastName;

    @Column
    private String phoneNumber;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    @OneToOne(fetch = FetchType.EAGER, optional = false)
    private SystemUser systemUser;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private RepresentativeStatus representativeStatus = RepresentativeStatus.ACTIVE;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

    public void assignUser(final SystemUser systemUser) {
        Preconditions.nonNull(systemUser);
        this.systemUser = systemUser;
    }

    /*
        public void deactivate() {
            this.status = RepresentativeStatus.INACTIVE;
        }

        public void changeInfo(String newPhone) {
            this.phoneNumber = newPhone;
        }
    */
    public String getEmail() {
        return systemUser.email().toString();
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }
}