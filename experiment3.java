import java.util.Scanner;

public class experiment3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read integer input
        int intValue = sc.nextInt();

        // Implicit type conversion (int to double)
        double doubleValue = intValue;

        // Print values
        System.out.println("Integer value: " + intValue);
        System.out.println("Converted double value: " + doubleValue);

        sc.close();
    }
}
