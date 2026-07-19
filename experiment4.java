import java.util.Scanner;

public class experiment4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read double input
        double doubleValue = sc.nextDouble();

        // Explicit type casting (double to int)
        int intValue = (int) doubleValue;

        // Print values
        System.out.println("Original double value: " + doubleValue);
        System.out.println("Converted int value: " + intValue);

        sc.close();
    }
}
