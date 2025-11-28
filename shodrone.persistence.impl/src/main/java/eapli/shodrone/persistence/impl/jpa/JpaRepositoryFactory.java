package eapli.shodrone.persistence.impl.jpa;

import eapli.framework.infrastructure.pubsub.impl.simplepersistent.repositories.EventConsumptionRepository;
import eapli.framework.infrastructure.pubsub.impl.simplepersistent.repositories.EventRecordRepository;
import eapli.shodrone.Application;
import eapli.shodrone.customer.repositories.CustomerRepository;
import eapli.shodrone.drone.repositories.DroneRepository;
import eapli.shodrone.droneModel.repositories.DroneModelRepository;
import eapli.shodrone.figures.repositories.FigureRepository;
import eapli.shodrone.infrastructure.persistence.RepositoryFactory;
import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.authz.domain.repositories.UserRepository;
import eapli.framework.infrastructure.authz.repositories.impl.jpa.JpaAutoTxUserRepository;
//import eapli.shodrone.persistence.impl.inmemory.InMemoryShodroneUserRepository;
import eapli.shodrone.maintenance.repositories.MaintenanceRecordRepository;
import eapli.shodrone.maintenanceType.repositories.MaintenanceTypeReportingRepository;
import eapli.shodrone.maintenanceType.repositories.MaintenanceTypeRepository;
import eapli.shodrone.shodroneusermanagement.repositories.ShodroneUserRepository;
import eapli.shodrone.shodroneusermanagement.repositories.SignupRequestRepository;
import eapli.shodrone.showProposal.repositories.ShowProposalRepository;
import eapli.shodrone.showRequest.repositories.ShowRequestRepository;


public class JpaRepositoryFactory implements RepositoryFactory {

    @Override
    public TransactionalContext newTransactionalContext() {
        return JpaAutoTxUserRepository.buildTransactionalContext(
                Application.settings().persistenceUnitName(),
                Application.settings().extendedPersistenceProperties());
    }

    @Override
    public EventConsumptionRepository eventConsumption() {
        return null;
    }

    @Override
    public EventRecordRepository eventRecord() {
        return null;
    }

    @Override
    public UserRepository users(final TransactionalContext autoTx) {
        return new JpaAutoTxUserRepository(autoTx);
    }

    @Override
    public UserRepository users() {
        return new JpaAutoTxUserRepository(Application.settings().persistenceUnitName(),
                Application.settings().extendedPersistenceProperties());
    }

    @Override
    public ShodroneUserRepository shodroneUsers(final TransactionalContext tx) {
        return null;
//        return new InMemoryShodroneUserRepository();
    }

    @Override
    public ShodroneUserRepository shodroneUsers() {
        return shodroneUsers(null);
    }

    @Override
    public FigureRepository figure() {
        return new JpaFigureRepository(newTransactionalContext());
    }

    @Override
    public FigureRepository figure(final TransactionalContext autoTx) {
        return null;
    }

    @Override
    public CustomerRepository customerRepository() {
        return new JpaCustomerRepository(newTransactionalContext());
    }

    @Override
    public CustomerRepository customerRepository(final TransactionalContext autoTx) {
        return null;
    }

    @Override
    public SignupRequestRepository signupRequests() {
        return null;
    }

    @Override
    public SignupRequestRepository signupRequests(final TransactionalContext autoTx) {
        return null;
    }

    @Override
    public MaintenanceRecordRepository maintenanceRecordRepository() {
        return new JpaMaintenanceRecordRepository(newTransactionalContext());
    }

    @Override
    public MaintenanceRecordRepository maintenanceRecordRepository(final TransactionalContext autoTx) {
        return new JpaMaintenanceRecordRepository(autoTx);
    }

    @Override
    public MaintenanceTypeRepository maintenanceTypes() {
        return new JpaMaintenanceTypeRepository(newTransactionalContext());
    }

    @Override
    public MaintenanceTypeRepository maintenanceTypes(final TransactionalContext autoTx) {
        return new JpaMaintenanceTypeRepository(autoTx);
    }

    @Override
    public MaintenanceTypeReportingRepository maintenanceTypeReportingRepository() {
        return new JpaMaintenanceTypeReportingRepository(newTransactionalContext());
    }

    @Override
    public MaintenanceTypeReportingRepository maintenanceTypeReportingRepository(final TransactionalContext autoTx) {
        return new JpaMaintenanceTypeReportingRepository(autoTx);
    }

    @Override
    public DroneModelRepository droneModelRepository() {
        return new JpaDroneModelRepository(newTransactionalContext());
    }
    @Override
    public DroneModelRepository droneModelRepository(TransactionalContext autoTx) {
        return new JpaDroneModelRepository(autoTx);
    }

    @Override
    public DroneRepository droneRepository() {
        return new JpaDroneRepository(newTransactionalContext());
    }

    @Override
    public DroneRepository droneRepository(final TransactionalContext autoTx) {
        return new JpaDroneRepository(autoTx);
    }

    @Override
    public ShowProposalRepository showProposalRepository() {
        return new JpaShowProposalRepository(newTransactionalContext());
    }

    @Override
    public ShowProposalRepository showProposalRepository(final TransactionalContext autoTx) {
        return new JpaShowProposalRepository(autoTx);
    }

    @Override
    public ShowRequestRepository showRequestRepository() {
        return new JpaShowRequestRepository(newTransactionalContext());
    }
    @Override
    public ShowRequestRepository showRequestRepository(TransactionalContext autoTx) {
        return new JpaShowRequestRepository(autoTx);
    }
    @Override
    public ShowRequestRepository showRequests() {
        return new JpaShowRequestRepository(newTransactionalContext());
    }


    }
