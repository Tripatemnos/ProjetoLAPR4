package eapli.shodrone.app.backoffice.console.presentation.CollaboratorCRM;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.shodrone.customer.application.AddCustomerRepresentativeController;

import java.util.regex.Pattern;

public class AddCustomerRepresentativeUI extends AbstractUI {

    private final AddCustomerRepresentativeController controller = new AddCustomerRepresentativeController();

    private static final Pattern VAT_PATTERN = Pattern.compile("^[A-Z]{2}[0-9A-Z]{8,12}$");
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[\\w\\.-]+@[\\w\\.-]+\\.\\w{2,}$");
    private static final Pattern PASSWORD_PATTERN = Pattern.compile("^(?=.*[A-Za-z])(?=.*\\d).{8,}$"); // Deve ter pelo menos 8 caracteres, incluindo letras e números.
    private static final Pattern PHONE_PATTERN = Pattern.compile("^[29]\\d{8}$");   // Apenas 9 dígitos começando por 2 ou 9

    @Override
    protected boolean doShow() {
        boolean success = false;
        do {
            try {
                final String vatNumber = Console.readLine("VAT do Cliente:");
                if (vatNumber == null || vatNumber.isBlank() || !VAT_PATTERN.matcher(vatNumber).matches()) {
                    System.out.println("VAT inválido. Exemplo: PT123456789");
                    continue;
                }

                final String firstName = Console.readLine("Primeiro Nome do Representante:");
                if (firstName == null || firstName.isBlank()) {
                    System.out.println("Primeiro nome é obrigatório.");
                    continue;
                }

                final String lastName = Console.readLine("Último Nome do Representante:");
                if (lastName == null || lastName.isBlank()) {
                    System.out.println("Último nome é obrigatório.");
                    continue;
                }

                final String email = Console.readLine("Email do Representante:");
                if (email == null || email.isBlank() || !EMAIL_PATTERN.matcher(email).matches()) {
                    System.out.println("Email inválido.");
                    continue;
                }

                final String phoneNumber = Console.readLine("Número de Telefone do Representante :");
                if (phoneNumber == null || phoneNumber.isBlank() || !PHONE_PATTERN.matcher(phoneNumber).matches()) {
                    System.out.println("Número de telefone inválido.");
                    continue;
                }

                final String position = Console.readLine("Cargo (Position):");
                if (position == null || position.isBlank()) {
                    System.out.println("Cargo é obrigatório.");
                    continue;
                }

                final String password = Console.readLine("Password do Representante:");
                if (password == null || !PASSWORD_PATTERN.matcher(password).matches()) {
                    System.out.println("Password inválida. Deve ter pelo menos 8 caracteres, incluindo letras e números.");
                    continue;
                }

                controller.addRepresentativeToCustomer(
                        vatNumber, firstName, lastName, email, phoneNumber, position, password
                );

                System.out.println("Representante adicionado com sucesso!");
                success = true;
            } catch (Exception e) {
                System.out.println("Erro ao adicionar representante: " + e.getMessage());
                System.out.println("Tente novamente.\n");
            }
        } while (!success);
        return false;
    }

    @Override
    public String headline() {
        return "Adicionar Representante de Cliente";
    }
}