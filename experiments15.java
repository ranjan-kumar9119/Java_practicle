import java.util.Scanner;

class Employee {
    // Private instance variable
    private String name;

    // Static variable to count employees
    private static int employeeCount = 0;

    // Constructor
    public Employee(String name) {
        this.name = name;
        employeeCount++;   // increment count when object is created
    }

    // Static method to get employee count
    public static int getEmployeeCount() {
        return employeeCount;
    }
}

public class experiments15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Number of employees
        int n = sc.nextInt();
        sc.nextLine(); // consume newline

        // Create employee objects
        for (int i = 0; i < n; i++) {
            String name = sc.nextLine();
            new Employee(name);
        }

        // Print total employees
        System.out.println("Total Employees: " + Employee.getEmployeeCount());

        sc.close();
    }
}
