import java.util.Scanner;

public class experiment1 {
    public static void main(String[] args) {
       Scanner sc=new Scanner(System.in);
        // Reading inputs
        int n = sc.nextInt();
        float f = sc.nextFloat();
        char c = sc.next().charAt(0);

        // Printing output
        System.out.println("Integer: " + n);
        System.out.println("Float: " + f);
        System.out.println("Character: " + c);

        sc.close();
    }
    
}
