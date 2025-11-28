package eapli.shodrone.showProposal.domain;

import eapli.framework.domain.model.AggregateRoot;
import eapli.shodrone.customer.domain.Address;
import eapli.shodrone.customer.domain.Entities.Customer;
import eapli.shodrone.droneModel.domain.DroneModel;
import eapli.shodrone.figures.domain.FigureID;
import eapli.shodrone.shared.domain.Date;
import eapli.shodrone.shared.domain.Description;
import eapli.shodrone.shared.domain.Name;
import eapli.shodrone.showRequest.domain.Duration;
import eapli.shodrone.showRequest.domain.NumberOfDrones;
import eapli.shodrone.showRequest.domain.ShowRequest;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.lang.Nullable;

import java.util.*;

/**
 * Represents a show proposal, containing all relevant information such as name, duration,
 * number of drones, date, description, preview video, address, customer, and proposal status.
 */
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Generated
@Table(name = "show_proposal")
public class ShowProposal implements AggregateRoot<UUID> {

    /**
     * Unique identifier for the show proposal.
     */
    @Id
    @GeneratedValue
    private UUID showProposalId;

    /**
     * Name of the show proposal.
     */
    @Embedded
    @Column(name = "showP_name", nullable = false)
    private Name name;

    /**
     * Associated show request for this proposal.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "show_request_id", nullable = false)
    private ShowRequest showRequest;

    /**
     * Duration of the show.
     */
    @Embedded
    @Column(name = "duration", nullable = false)
    private Duration duration;

    /**
     * Number of drones required for the show.
     */
    @Embedded
    @Column(name = "number_of_drones")
    private NumberOfDrones numberOfDrones;

    /**
     * Date and time of the show.
     */
    @Embedded
    @Column(name = "date_time", nullable = false)
    private Date dateTime;

    /**
     * Description of the show proposal.
     */
    @Embedded
    @Column(name = "description", nullable = false)
    private Description description;

    /**
     * Preview video for the show.
     */
    @Nullable
    @Embedded
    @Column(name = "preview_video")
    private PreviewVideo previewVideo;

    /**
     * Map of drone models and their respective quantities for the show.
     */
    @Nullable
    @ElementCollection
    @CollectionTable(name = "drone_models", joinColumns = @JoinColumn(name = "show_proposal_id"))
    Map<DroneModel, Integer> droneModels;

    /**
     * List of figures associated with the show.
     */
    @Nullable
    @ElementCollection
    @Column(name = "figure")
    private List<FigureID> figures;

    /**
     * Address where the show will take place.
     */
    @Embedded
    @Column(name = "address", nullable = false)
    private Address address;

    /**
     * Customer associated with the show proposal.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    private Customer customer;

    /**
     * Current status of the show proposal.
     */
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private ProposalStatus proposalStatus = ProposalStatus.DRAFT;

    /**
     * Template associated with the show proposal.
     */
    @Nullable
    @Lob
    @Column(name = "template")
    private String template;

    /**
     * SystemUser que registou o template.
     */
    @Nullable
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "template_registered_by_user_id")
    private eapli.framework.infrastructure.authz.domain.model.SystemUser templateRegisteredByUser;

    /**
     * Static factory method to create a new ShowProposal instance.
     *
     * @param name           Name of the proposal.
     * @param showRequest    Associated show request.
     * @param duration       Duration of the show.
     * @param numberOfDrones Number of drones required.
     * @param dateTime       Date and time of the show.
     * @param description    Description of the proposal.
     * @param previewVideo   Preview video for the show.
     * @param address        Address of the show.
     * @param customer       Associated customer.
     * @param proposalStatus Initial status of the proposal.
     * @param figures        List of figures associated.
     * @return A new ShowProposal instance.
     * @throws IllegalArgumentException if any required field is null.
     */
    public static ShowProposal create(Name name,
                                      ShowRequest showRequest,
                                      Duration duration,
                                      NumberOfDrones numberOfDrones,
                                      Date dateTime,
                                      Description description,
                                      PreviewVideo previewVideo,
                                      Map<DroneModel, Integer> droneModels,
                                      Address address,
                                      Customer customer,
                                      ProposalStatus proposalStatus, List<FigureID> figures) {

        if (name == null || duration == null || showRequest == null || numberOfDrones == null || dateTime == null ||
                description == null || address == null || customer == null || proposalStatus == null) {
            throw new IllegalArgumentException("All fields must be provided.");
        }
        if (figures == null)
            figures = new ArrayList<>();

        return ShowProposal.builder()
                .name(name)
                .showRequest(showRequest)
                .duration(duration)
                .numberOfDrones(numberOfDrones)
                .dateTime(dateTime)
                .description(description)
                .address(address)
                .customer(customer)
                .droneModels(droneModels)
                .proposalStatus(proposalStatus)
                .figures(figures)
                .build();

    }

    /**
     * Checks if two ShowProposal objects are equal based on their unique identifier.
     *
     * @param o The object to compare.
     * @return true if the objects are equal, false otherwise.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ShowProposal that = (ShowProposal) o;
        return Objects.equals(showProposalId, that.showProposalId);
    }

    /**
     * Computes the hash code based on the unique identifier.
     *
     * @return The hash code of the object.
     */
    @Override
    public int hashCode() {
        return Objects.hash(showProposalId);
    }

    /**
     * Checks if two ShowProposal objects are semantically equal.
     *
     * @param other The object to compare.
     * @return true if the objects are semantically equal, false otherwise.
     */
    @Override
    public boolean sameAs(Object other) {
        if (!(other instanceof ShowProposal)) return false;
        ShowProposal that = (ShowProposal) other;
        return Objects.equals(this.showProposalId, that.showProposalId);
    }

    /**
     * Changes the status of the show proposal.
     *
     * @param newStatus The new status to set.
     * @throws IllegalArgumentException if the new status is null.
     */
    public void changeStatus(ProposalStatus newStatus) {
        if (newStatus == null) throw new IllegalArgumentException("Status cannot be null.");
        this.proposalStatus = newStatus;
    }

    /**
     * Returns the unique identifier of the show proposal.
     *
     * @return The unique identifier (UUID).
     */
    @Override
    public UUID identity() {
        return showProposalId;
    }

    /**
     * Registers or updates the template and the SystemUser who registered it.
     *
     * @param template         Content of the template.
     * @param registeredByUser SystemUser who registered the template.
     */
    public void registerTemplate(String template, eapli.framework.infrastructure.authz.domain.model.SystemUser registeredByUser) {
        this.template = template;
        this.templateRegisteredByUser = registeredByUser;
    }
}