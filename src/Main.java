import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        // Predefined account (dummy data)
        BankAccount account = new BankAccount(10101, 5000.00);

        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Enter your Account Number: ");
            int enteredAccNo = scanner.nextInt();

            account.verifyAccount(enteredAccNo);

            System.out.println("\n------ MENU ------");
            System.out.println("1. View Balance");
            System.out.println("2. Withdraw Money");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    account.viewBalance();
                    break;

                case 2:
                    System.out.print("Enter amount to withdraw: ");
                    double amount = scanner.nextDouble();
                    account.withdraw(amount);
                    break;

                default:
                    System.out.println("❌ Invalid choice.");
            }

        } catch (AccountMismatchException e) {
            System.out.println(e.getMessage());
        } catch (BankException e) {
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println("❌ Unexpected error occurred.");
        } finally {
            scanner.close();
            System.out.println("\nThank you for using our bank service.");
        }
    }
}
