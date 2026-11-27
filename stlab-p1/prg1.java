package prg1;
import java.util.Scanner;
public class prg1 {
    private static final String VALID_PIN = "1234";
    private static final String VALID_ACCOUNT_TYPE = "Savings";
    private static double balance = 5000.0;
    private static int pinAttempts = 0;
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (pinAttempts < 3) {
            System.out.print("Enter your PIN: ");
            String enteredPin = scanner.nextLine();
            if (enteredPin.equals(VALID_PIN)) {
                System.out.println("PIN verified successfully");
                break;
            } else {
                pinAttempts++;
                System.out.println(
                    "Incorrect PIN. Attempts left: " + (3 - pinAttempts)
                );
            }
        }
        if (pinAttempts == 3) {

            System.out.println(
                "Account locked due to 3 incorrect PIN attempts."
            );
            scanner.close();
            return;
        }
        System.out.print("Enter account type (Savings/Current): ");
        String accountType = scanner.nextLine();
        if (!accountType.equalsIgnoreCase(VALID_ACCOUNT_TYPE)) {
            System.out.println(
                "Invalid account type. Transaction failed."
            );
            scanner.close();
            return;
        }
        System.out.print("Enter amount to withdraw: ");
        double amount = scanner.nextDouble();
        if (amount <= balance) {
            balance = balance - amount;
            System.out.println("Withdrawal successful.");
            System.out.println("Remaining balance: " + balance);
        } else {
            System.out.println("Insufficient balance.");
            System.out.println("Transaction failed.");
        }
        scanner.close();
    }
}