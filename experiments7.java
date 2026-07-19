import java.util.Scanner;

class Car {
    String model;
    String manufacturer;
    int year;
    double price;

    // Method to display car specifications
    void display() {
        System.out.println("Car Specifications:");
        System.out.println("Car Model: " + model);
        System.out.println("Manufacturer: " + manufacturer);
        System.out.println("Year of Manufacture: " + year);
        System.out.printf("Price: $%.2f%n", price);
    }
}

public class experiments7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Number of cars
        int n = sc.nextInt();
        sc.nextLine(); // consume newline

        for (int i = 0; i < n; i++) {
            Car car = new Car();

            // Read car details
            car.model = sc.nextLine();
            car.manufacturer = sc.nextLine();
            car.year = sc.nextInt();
            car.price = sc.nextDouble();
            sc.nextLine(); // consume newline

            // Display details
            car.display();
        }

        sc.close();
    }
}
