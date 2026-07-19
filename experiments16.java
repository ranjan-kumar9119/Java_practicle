import java.util.Scanner;

public class experiments16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read rows and columns
        int rows = sc.nextInt();
        int cols = sc.nextInt();

        int[][] matrix = new int[rows][cols];

        // Read matrix elements
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        // Read scalar value
        int scalar = sc.nextInt();

        // Print result
        System.out.println("Resulting matrix after scalar multiplication:");

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print(matrix[i][j] * scalar + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}
