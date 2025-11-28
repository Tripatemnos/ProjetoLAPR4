//package eapli.shodrone.app.backoffice.console.presentation.authz;
//
//import eapli.framework.presentation.console.AbstractUI;
//import eapli.framework.io.util.Console;
//import eapli.shodrone.customer.domain.Address;
//import eapli.shodrone.customer.domain.Entities.Customer;
//import eapli.shodrone.customer.domain.VatNumber;
//import eapli.shodrone.shared.domain.Date;
//import eapli.shodrone.shared.domain.Description;
//import eapli.shodrone.infrastructure.persistence.PersistenceContext;
//import eapli.shodrone.showRequest.application.EditShowRequestController;
//import eapli.shodrone.showRequest.domain.Duration;
//import eapli.shodrone.showRequest.domain.NumberOfDrones;
//import eapli.shodrone.showRequest.domain.ShowRequest;
//import eapli.shodrone.showRequest.repositories.ShowRequestRepository;
//
//import java.time.LocalDateTime;
//
//import java.util.Optional;
//import java.util.UUID;
//
//
//public class EditShowRequestUI extends AbstractUI {
//
//    private final EditShowRequestController controller;
//
//    public EditShowRequestUI() {
//        // Instancia o repositório e o controller internamente
//        ShowRequestRepository repo = PersistenceContext.repositories().showRequests();
//        this.controller = new EditShowRequestController(repo);
//    }
//
//    @Override
//    protected boolean doShow() {
//        final String idStr = Console.readLine("ID da ShowRequest a editar:");
//        final UUID id = UUID.fromString(idStr);
//
//        Optional<ShowRequest> result = controller.findById(id);
//
//        if (result.isEmpty()) {
//            System.out.println("ShowRequest não encontrada.");
//            return false;
//        }
//
//        ShowRequest sr = result.get();
//
//        Description description = sr.getDescription();
//        NumberOfDrones drones = sr.getNumberOfDrones();
//        Duration duration = sr.getDuration();
//        Address address = sr.getAddress();
//        Date dataTime = sr.getDataTime();
//
//
//        VatNumber vatNumber = sr.getCustomer().getVatNumber();
//
//        boolean continuar = true;
//
//        while (continuar) {
//
//            int escolha = -1;
//            while (escolha < 1 || escolha > 5) {
//                System.out.println("Escolha o campo a editar:");
//                System.out.println("1 - Descrição");
//                System.out.println("2 - Número de drones");
//                System.out.println("3 - Duração");
//                System.out.println("4 - Morada");
//                System.out.println("5 - Data e hora");
//                try {
//                    escolha = Integer.parseInt(Console.readLine("Opção (1-5):"));
//                } catch (NumberFormatException e) {
//                    System.out.println("Por favor, insere um número válido.");
//                }
//            }
//            switch (escolha) {
//                case 1:
//                    String descStr = Console.readLine("Nova descrição:");
//                    description = new Description(descStr);
//                    break;
//
//                case 2:
//                    String dronesStr = Console.readLine("Novo número de drones:");
//                    drones = new NumberOfDrones(Integer.parseInt(dronesStr));
//                    break;
//
//                case 3:
//                    String durStr = Console.readLine("Nova duração (min):");
//                    duration = new Duration(Integer.parseInt(durStr), 0);
//                    break;
//
//                case 4:
//                    String rua = Console.readLine("Rua:");
//                    String city = Console.readLine("Cidade:");
//                    String zip = Console.readLine("Código Postal:");
//                    address = new Address(rua, city, zip);
//                    break;
//
//                case 5:
//                    String dataStr = Console.readLine("Nova data e hora (AAAA-MM-DDTHH:MM):");
//                    dataTime = new Date(LocalDateTime.parse(dataStr));
//                    break;
//
//                case 6:
//                    break;
//            }
//
//            String resposta = Console.readLine("\nQueres editar outro campo? (s/n):").toLowerCase();
//            continuar = resposta.equals("s");
//        }
//
//        controller.editShowRequest(sr, duration, drones, description, address, Customer.builder().build(), dataTime);
//        System.out.println("\n✅ ShowRequest atualizada com sucesso.");
//
//        return true;
//    }
//
//
//    @Override
//    public String headline() {
//        return "Editar ShowRequest";
//    }
//
//}
