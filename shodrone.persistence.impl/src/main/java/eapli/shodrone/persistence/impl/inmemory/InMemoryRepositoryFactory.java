//package eapli.shodrone.persistence.impl.inmemory;
//
//import eapli.framework.domain.repositories.TransactionalContext;
//import eapli.framework.infrastructure.authz.domain.repositories.UserRepository;
//import eapli.framework.infrastructure.authz.repositories.impl.inmemory.InMemoryUserRepository;
//import eapli.framework.infrastructure.pubsub.impl.simplepersistent.repositories.EventConsumptionRepository;
//import eapli.framework.infrastructure.pubsub.impl.simplepersistent.repositories.EventRecordRepository;
//import eapli.shodrone.customer.repositories.CustomerRepository;
//import eapli.shodrone.figures.repositories.FigureRepository;
//import eapli.shodrone.infrastructure.persistence.RepositoryFactory;
//import eapli.shodrone.shodroneusermanagement.repositories.ShodroneUserRepository;
//import eapli.shodrone.shodroneusermanagement.repositories.SignupRequestRepository;
//import eapli.shodrone.usermanagement.domain.Roles;
//import eapli.shodrone.usermanagement.domain.UserBuilderHelper;
//
//public class InMemoryRepositoryFactory implements RepositoryFactory {
//
//	@Override
//	public TransactionalContext newTransactionalContext() {
//		return null;
//	}
//
//	@Override
//	public UserRepository users(final TransactionalContext tx) {
//		final var repo = new InMemoryUserRepository();
//		final var userBuilder = UserBuilderHelper.builder();
//		userBuilder.withUsername("admin").withPassword("Password1").withName("joe", "admin")
//				.withEmail("joe@shodrone.com").withRoles(Roles.ADMIN);
//		final var newUser = userBuilder.build();
//		repo.save(newUser);
//		return repo;
//	}
//
//	@Override
//	public UserRepository users() {
//		return users(null);
//	}
//
//	@Override
//	public ShodroneUserRepository shodroneUsers(final TransactionalContext tx) {
//
//		return new InMemoryShodroneUserRepository();
//	}
//
//	@Override
//	public ShodroneUserRepository shodroneUsers() {
//		return shodroneUsers(null);
//	}
//
//	@Override
//	public SignupRequestRepository signupRequests() {
//		return signupRequests(null);
//	}
//
//	@Override
//	public SignupRequestRepository signupRequests(final TransactionalContext tx) {
//		return new InMemorySignupRequestRepository();
//	}
//
//	@Override
//	public CustomerRepository customerRepository() { return new InMemoryCustomerRepository();}
//
//	@Override
//	public CustomerRepository customerRepository(TransactionalContext autoTx) {
//		throw new UnsupportedOperationException("Transactions are not supported in in-memory mode.");
//	}
//
//	@Override
//	public FigureRepository figure() {
//		return new InMemoryFigureRepository();
//	}
//
//	@Override
//	public FigureRepository figure(TransactionalContext autoTx) {
//		throw new UnsupportedOperationException("Transactions are not supported in in-memory mode.");
//	}
//
//
//	public EventConsumptionRepository eventConsumption() {
//		return null;
//	}
//
//	@Override
//	public EventRecordRepository eventRecord() {
//		return null;
//	}
//
//}
