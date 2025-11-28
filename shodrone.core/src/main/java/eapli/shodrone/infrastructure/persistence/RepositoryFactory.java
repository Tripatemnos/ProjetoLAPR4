/*
 * Copyright (c) 2013-2024 the original author or authors.
 *
 * MIT License
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in
 * all copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
 * SOFTWARE.
 */
package eapli.shodrone.infrastructure.persistence;

import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.authz.domain.repositories.UserRepository;
import eapli.framework.infrastructure.pubsub.impl.simplepersistent.repositories.EventConsumptionRepository;
import eapli.framework.infrastructure.pubsub.impl.simplepersistent.repositories.EventRecordRepository;

import eapli.shodrone.drone.domain.Drone;
import eapli.shodrone.drone.repositories.DroneRepository;
import eapli.shodrone.droneModel.repositories.DroneModelRepository;
import eapli.shodrone.figures.repositories.FigureRepository;
import eapli.shodrone.maintenance.repositories.MaintenanceRecordRepository;
import eapli.shodrone.maintenanceType.repositories.MaintenanceTypeReportingRepository;
import eapli.shodrone.maintenanceType.repositories.MaintenanceTypeRepository;
import eapli.shodrone.shodroneusermanagement.repositories.ShodroneUserRepository;
import eapli.shodrone.shodroneusermanagement.repositories.SignupRequestRepository;
import eapli.shodrone.customer.repositories.CustomerRepository;
import eapli.shodrone.showProposal.repositories.ShowProposalRepository;
import eapli.shodrone.showRequest.repositories.ShowRequestRepository;
//import eapli.shodrone.showrequestmanagement.repositories.ShowRequestRepository;
/**
 * Abstract factory of repository interfaces for the Shodrone system.
 */
public interface RepositoryFactory {

    EventConsumptionRepository eventConsumption();

    EventRecordRepository eventRecord();

    TransactionalContext newTransactionalContext();

    /**
     *
     * @param autoTx
     *            the transactional context to enrol
     * @return
     */
    UserRepository users(TransactionalContext autoTx);

    /**
     * repository will be created in auto transaction mode
     *
     * @return
     */
    UserRepository users();

    CustomerRepository customerRepository();

    CustomerRepository customerRepository(TransactionalContext autoTx);

    ShodroneUserRepository shodroneUsers(TransactionalContext autoTx);

    ShodroneUserRepository shodroneUsers();

    SignupRequestRepository signupRequests(TransactionalContext autoTx);

    SignupRequestRepository signupRequests();

    ShowProposalRepository showProposalRepository();
    ShowProposalRepository showProposalRepository(TransactionalContext autoTx);

    ShowRequestRepository showRequestRepository();
    ShowRequestRepository showRequestRepository(TransactionalContext autoTx);

    FigureRepository figure();

    FigureRepository figure(TransactionalContext autoTx);

    ShowRequestRepository showRequests();

    DroneRepository droneRepository();
    DroneRepository droneRepository(TransactionalContext autoTx);

    DroneModelRepository droneModelRepository();
    DroneModelRepository droneModelRepository(TransactionalContext autoTx);

    MaintenanceTypeRepository maintenanceTypes();
    MaintenanceTypeRepository maintenanceTypes(TransactionalContext autoTx);

    MaintenanceTypeReportingRepository maintenanceTypeReportingRepository();
    MaintenanceTypeReportingRepository maintenanceTypeReportingRepository(TransactionalContext autoTx);

    MaintenanceRecordRepository maintenanceRecordRepository();
    MaintenanceRecordRepository maintenanceRecordRepository(TransactionalContext autoTx);


}
