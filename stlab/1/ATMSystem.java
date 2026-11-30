import java.util.Scanner;

// ============================================================================
// EXPERIMENT 1: ATM System (Page 9-13 of Lab Manual)
// Program: ATMSystem.java
// Objective: Design and develop an ATM program with test cases for:
//   i. Invalid account type
//   ii. Successful selection of amount to be withdrawn
//   iii. Amount to withdraw is greater than possible balance
//   iv. Enter wrong PIN number 3 times (account lock)
// ============================================================================

public class ATMSystem {

    // Constant for valid PIN
    private static final String VALID_PIN = "1234";

    // Constant for valid account type
    private static final String VALID_ACCOUNT_TYPE = "Savings";

    // Initial account balance
    private static double balance = 5000.0;

    // Counter for PIN attempts
    private static int pinAttempts = 0;

    public static void main(String[] args) {

        // Create Scanner object to read user input
        Scanner scanner = new Scanner(System.in);

        // ====================================================================
        // STEP 1: PIN Verification
        // Allow up to 3 attempts. If PIN is wrong 3 times, lock the account.
        // ====================================================================
        while (pinAttempts < 3) {

            // Prompt user to enter PIN
            System.out.print("Enter your PIN: ");

            // Read PIN as a string
            String enteredPin = scanner.nextLine();

            // Check if entered PIN matches the valid PIN
            if (enteredPin.equals(VALID_PIN)) {

                // PIN is correct, exit the PIN verification loop
                System.out.println("PIN verified successfully.");
                break;

            } else {

                // PIN is incorrect, increment attempt counter
                pinAttempts++;

                // Show remaining attempts
                System.out.println("Incorrect PIN. Attempts left: " + (3 - pinAttempts));
            }
        }

        // ====================================================================
        // Check if all 3 PIN attempts were exhausted
        // ====================================================================
        if (pinAttempts == 3) {

            // Lock the account due to 3 incorrect PIN attempts
            System.out.println("Account locked due to 3 incorrect PIN attempts.");

            // Exit the program
            return;
        }

        // ====================================================================
        // STEP 2: Account Type Selection
        // Valid account type must be "Savings"
        // ====================================================================
        System.out.print("Enter account type (Savings/Current): ");
        String accountType = scanner.nextLine();

        // Validate account type (case-insensitive comparison)
        if (!accountType.equalsIgnoreCase(VALID_ACCOUNT_TYPE)) {

            // Invalid account type, transaction fails
            System.out.println("Invalid account type. Transaction failed.");
            return;
        }

        // ====================================================================
        // STEP 3: Withdrawal
        // Prompt user for withdrawal amount and validate against balance
        // ====================================================================
        System.out.print("Enter amount to withdraw: ");
        double amount = scanner.nextDouble();

        // Check if withdrawal amount is within available balance
        if (amount <= balance) {

            // Deduct amount from balance
            balance -= amount;

            // Display successful withdrawal message
            System.out.println("Withdrawal successful. Remaining balance: " + balance);

        } else {

            // Insufficient balance
            System.out.println("Insufficient balance. Transaction failed.");
        }

        // Close the scanner to release resources
        scanner.close();
    }
}