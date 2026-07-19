import java.util.Scanner;

class BankAccount {
    int accountNumber;
    String accountHolderName;
    double balance;

    // Constructor with default balance = 0
    BankAccount(int accNo, String name) {
        accountNumber = accNo;
        accountHolderName = name;
        balance = 0.0;
    }

    // Constructor with initial balance
    BankAccount(int accNo, String name, double bal) {
        accountNumber = accNo;
        accountHolderName = name;
        balance = bal;
    }

    // Method to print account details
    void display() {
        System.out.println(accountNumber + " " + accountHolderName + " " + balance);
    }
}

public class experiments10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        sc.nextLine(); // consume newline

        for (int i = 0; i < N; i++) {
            String line = sc.nextLine();
            String[] parts = line.split(" ");

            BankAccount account;

            if (parts.length == 2) {
                int accNo = Integer.parseInt(parts[0]);
                String name = parts[1];
                account = new BankAccount(accNo, name);
            } else {
                int accNo = Integer.parseInt(parts[0]);
                String name = parts[1];
                double balance = Double.parseDouble(parts[2]);
                account = new BankAccount(accNo, name, balance);
            }

            account.display();
        }

        sc.close();
    }
}
