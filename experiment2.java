import java.util.Scanner;

public class experiment2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        // Reading inputs
        int a = sc.nextInt();
        int b = sc.nextInt();

        // Before swapping
        System.out.println("Before swapping: a = " + a + ", b = " + b);

        // Swapping without using a temporary variable
        a = a + b;
        b = a - b;
        a = a - b;

        // After swapping
        System.out.println("After swapping: a = " + a + ", b = " + b);

        sc.close();
    }
    
}
