import java.util.Scanner;

// Custom Exception
class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String message) {
        super(message);
    }
}

public class experiments19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int balance = sc.nextInt();
        int withdrawal = sc.nextInt();

        try {
            // Check for sufficient balance
            if (withdrawal > balance) {
                throw new InsufficientFundsException("Insufficient funds!");
            }

            // Successful withdrawal
            int remaining = balance - withdrawal;
            System.out.println("Withdrawal successful. Remaining balance: " + remaining);

        } catch (InsufficientFundsException e) {
            // Handle custom exception
            System.out.println("Error: " + e.getMessage());

        } finally {
            // Always executed
            System.out.println("Transaction completed.");
        }

        sc.close();
    }
}
