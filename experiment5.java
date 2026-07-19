import java.util.Scanner;

public class experiment5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read inputs
        int a = sc.nextInt();
        int b = sc.nextInt();

        // Print comparisons
        System.out.println("Comparing " + a + " and " + b + ":");
        System.out.println(a + " > " + b + ": " + (a > b));
        System.out.println(a + " < " + b + ": " + (a < b));
        System.out.println(a + " == " + b + ": " + (a == b));
        System.out.println(a + " != " + b + ": " + (a != b));
        System.out.println(a + " >= " + b + ": " + (a >= b));
        System.out.println(a + " <= " + b + ": " + (a <= b));

        sc.close();
    }
}
