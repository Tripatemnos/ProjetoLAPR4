//package eapli.shodrone.app.backoffice.console.presentation.authz;
//
//
//import eapli.framework.io.util.Console;
//import eapli.framework.presentation.console.AbstractUI;
//import eapli.shodrone.customer.application.AddCustomerRepresentativeController;
//import eapli.shodrone.customer.domain.Address;
//import eapli.shodrone.customer.domain.Entities.Customer;
//import eapli.shodrone.customer.domain.VatNumber;
//import eapli.shodrone.shared.domain.Date;
//import eapli.shodrone.shared.domain.Description;
//import eapli.shodrone.infrastructure.persistence.PersistenceContext;
//import eapli.shodrone.showRequest.application.CreateShowRequestController;
//import eapli.shodrone.showRequest.domain.Duration;
//import eapli.shodrone.showRequest.domain.NumberOfDrones;
//import eapli.shodrone.showRequest.repositories.ShowRequestRepository;
//
//import java.time.LocalDateTime;
//
//public class CreateShowRequestUI extends AbstractUI {
//
//    private final CreateShowRequestController controller;
//
//    public CreateShowRequestUI() {
//        // Instancia o repositório e o controller internamente
//        ShowRequestRepository repo = PersistenceContext.repositories().showRequests();
//        this.controller = new CreateShowRequestController(repo);
//    }
//
//    @Override
//    protected boolean doShow() {
//        try {
//            final String desc = Console.readLine("Descrição do espetáculo:");
//            final String dur = Console.readLine("Duração em minutos:");
//            final String drones = Console.readLine("Número de drones:");
//            final String rua = Console.readLine("Rua:");
//            final String cidade = Console.readLine("Cidade:");
//            final String codigoPostal = Console.readLine("Código postal:");        LocalDateTime data = LocalDateTime.of(2025, 5, 21, 11, 33, 0);
//            final int dia = Console.readInteger("Dia:");
//            final int mes = Console.readInteger("Mes:");
//            final int ano = Console.readInteger("Ano:");
//            final int hora = Console.readInteger("Hora: (0-24)");
//            final int minutos = Console.readInteger("Minutos:");
//            LocalDateTime dataHora = LocalDateTime.of(ano, mes, dia, hora, minutos, 0);
//
//            Duration duration = new Duration(Integer.parseInt(dur), 0); // minutos, segundos
//            Description description = new Description(desc);
//            NumberOfDrones numberOfDrones = new NumberOfDrones(Integer.parseInt(drones));
//            Address address = new Address(rua, cidade, codigoPostal);
//            Date dataTime = new Date(dataHora);
//
//           // Pede o VAT Number ao utilizador
//           final String vatNumber = Console.readLine("VAT Number do cliente:");
//            VatNumber vatNumberObj = new VatNumber(vatNumber);
//
//        Customer customer = CreateShowRequestController.getCustomerByVatNumber(vatNumberObj);
//            if (customer == null) {
//                System.out.println("Cliente com VAT Number " + vatNumber + " não encontrado.");
//                return false;
//            }
//
//            // Cria o ShowRequest
//
//        controller.createShowRequest(duration, numberOfDrones, description, address, customer, dataTime);
//            System.out.println("ShowRequest criada com sucesso!");
//
//        } catch (Exception e) {
//            System.out.println("Erro ao criar ShowRequest: " + e.getMessage());
//        }
//
//        return true;
//    }
//
//    @Override
//    public String headline() {
//        return "Criar pedido de espetáculo (ShowRequest)";
//    }
//
//}
