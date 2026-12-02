import java.util.InputMismatchException;
import java.util.Scanner;

// Main class: dito kinukuha ang input at hinahandle ang exceptions.
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        BankAccount account = new BankAccount("ACC-1001", "Alex Cruz", 500.00);

        System.out.println("=== BANK ACCOUNT EXCEPTION GATEKEEPER ===");
        System.out.println("Account Created: " + account.getAccountNumber()
                + " (Holder: " + account.getAccountHolder()
                + ", Balance: $" + String.format("%.2f", account.getBalance()) + ")");

        try {
            System.out.print("Enter withdrawal amount: ");
            double withdrawal = input.nextDouble();

            try {
                account.withdraw(withdrawal);
            } catch (InsufficientFundsException | IllegalArgumentException e) {
                System.out.println("[EXCEPTION CAUGHT]: " + e.getMessage());
            }

            System.out.print("Enter deposit amount: ");
            double deposit = input.nextDouble();

            try {
                account.deposit(deposit);
            } catch (IllegalArgumentException e) {
                System.out.println("[EXCEPTION CAUGHT]: Invalid Amount! " + e.getMessage());
            }

        } catch (InputMismatchException e) {
            System.out.println("[EXCEPTION CAUGHT]: Please enter numbers only.");
        } finally {
            System.out.println("[SESSION COMPLETE]: Transaction log updated.");
            System.out.println("Current Balance: $" + String.format("%.2f", account.getBalance()));
            input.close();
        }
    }
}
