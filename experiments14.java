import java.util.Scanner;

class BankAccount {
    // Private balance (encapsulation)
    private int balance;

    // Constructor
    public BankAccount(int initialBalance) {
        if (initialBalance >= 0) {
            this.balance = initialBalance;
        } else {
            this.balance = 0;
        }
    }

    // Deposit method
    public void deposit(int amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println(balance);
        }
    }

    // Withdraw method
    public void withdraw(int amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println(balance);
        } else {
            System.out.println("Insufficient funds");
        }
    }

    // Check balance method (not mandatory for output)
    public int getBalance() {
        return balance;
    }
}

public class experiments14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read initial balance
        int initialBalance = sc.nextInt();

        BankAccount account = new BankAccount(initialBalance);

        // Number of operations
        int N = sc.nextInt();
        sc.nextLine(); // consume newline

        // Process operations
        for (int i = 0; i < N; i++) {
            String operation = sc.next();
            int amount = sc.nextInt();

            if (operation.equalsIgnoreCase("deposit")) {
                account.deposit(amount);
            } else if (operation.equalsIgnoreCase("withdraw")) {
                account.withdraw(amount);
            }
        }

        sc.close();
    }
}
