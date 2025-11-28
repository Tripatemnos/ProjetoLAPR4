//package eapli.shodrone.app.backoffice.console.presentation.authz;
//
//import eapli.framework.presentation.console.AbstractUI;
//import eapli.framework.io.util.Console;
//import eapli.shodrone.showRequest.application.ListShowRequestOfCustomersController;
//import eapli.shodrone.showRequest.domain.ShowRequest;
//
//public class ListShowRequestOfCustomersUI extends AbstractUI {
//
//    private final ListShowRequestOfCustomersController controller;
//
//    public ListShowRequestOfCustomersUI() {
//        // Instancia o repositório e o controller internamente
//        this.controller = new ListShowRequestOfCustomersController(
//                eapli.shodrone.infrastructure.persistence.PersistenceContext.repositories().showRequests(),
//                eapli.shodrone.infrastructure.persistence.PersistenceContext.repositories().customerRepository()
//        );
//    }
//
//        @Override
//    protected boolean doShow() {
//        // Pede o nome do cliente ao utilizador
//        String nomeCliente = Console.readLine("Nome do cliente:");
//
//        Iterable<ShowRequest> requests = controller.showRequestsForCustomerName(nomeCliente);
//
//        System.out.println("\nPedidos de espetáculo do cliente:");
//        for (ShowRequest request : requests) {
//            System.out.println(request);
//        }
//
//        return true;
//    }
//
//    @Override
//    public String headline() {
//        return "Listar ShowRequests por Nome de Cliente";
//    }
//}