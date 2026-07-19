import java.util.Scanner;

class MagicAccount {
    int balance;

    // Constructor to set initial balance
    MagicAccount(int balance) {
        this.balance = balance;   // using this keyword
    }

    // Method to deposit amount with special rule
    void deposit(int amount) {
        if (amount < this.balance) {
            this.balance = this.balance + amount;
        } else {
            this.balance = amount;
        }
    }
}

public class experiments12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read initial balance and deposit amount
        int initialBalance = sc.nextInt();
        int depositAmount = sc.nextInt();

        MagicAccount account = new MagicAccount(initialBalance);
        account.deposit(depositAmount);

        // Print updated balance
        System.out.println("Updated Balance: " + account.balance);

        sc.close();
    }
}
