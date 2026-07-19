// Final class
final class Bank {

    public double getInterestRate() {
        return 6.5;
    }
}

// Main class
public class experiments23 {

    public static void main(String[] args) {

        // Explanation output as required
        System.out.println("Cannot extend final class Bank");

        /*
         * If we try to write:
         * class SBI extends Bank
         * Java will give a compile-time error because
         * a final class cannot be inherited.
         */
    }
}