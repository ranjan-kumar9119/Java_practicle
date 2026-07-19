import java.util.Scanner;

class Rectangle {
    int length;
    int breadth;

    // Default constructor
    Rectangle() {
        length = 1;
        breadth = 1;
    }

    // Parameterized constructor
    Rectangle(int l, int b) {
        length = l;
        breadth = b;
    }

    // Method to calculate area
    int getArea() {
        return length * breadth;
    }
}

public class experiments11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        sc.nextLine(); // consume newline

        for (int i = 0; i < N; i++) {
            String line = sc.nextLine().trim();

            Rectangle rect;

            // If no dimensions given → default rectangle
            if (line.isEmpty()) {
                rect = new Rectangle();
            } 
            // If dimensions are given
            else {
                String[] parts = line.split(" ");
                int l = Integer.parseInt(parts[0]);
                int b = Integer.parseInt(parts[1]);
                rect = new Rectangle(l, b);
            }

            // Print area
            System.out.println(rect.getArea());
        }

        sc.close();
    }
}
