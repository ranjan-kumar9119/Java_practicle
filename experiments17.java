import java.util.Scanner;

// Base class
class Employee {
    protected String name;
    protected String id;
    protected int baseSalary;

    public Employee(String name, String id, int baseSalary) {
        this.name = name;
        this.id = id;
        this.baseSalary = baseSalary;
    }

    // Method to calculate salary (base version)
    public int calculateSalary() {
        return baseSalary;
    }

    // Display details
    public void display() {
        System.out.println("Name: " + name);
        System.out.println("ID: " + id);
        System.out.println("Salary: " + calculateSalary());
    }
}

// Manager subclass
class Manager extends Employee {
    private int teamBonus;

    public Manager(String name, String id, int baseSalary, int teamBonus) {
        super(name, id, baseSalary);
        this.teamBonus = teamBonus;
    }

    // Override salary calculation
    @Override
    public int calculateSalary() {
        return baseSalary + teamBonus;
    }
}

// Engineer subclass
class Engineer extends Employee {
    private int techBonus;

    public Engineer(String name, String id, int baseSalary, int techBonus) {
        super(name, id, baseSalary);
        this.techBonus = techBonus;
    }

    // Override salary calculation
    @Override
    public int calculateSalary() {
        return baseSalary + techBonus;
    }
}

public class experiments17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read common inputs
        String name = sc.nextLine();
        String id = sc.nextLine();
        int baseSalary = sc.nextInt();
        sc.nextLine(); // consume newline
        String type = sc.nextLine();
        int bonus = sc.nextInt();

        Employee emp;

        // Create object based on employee type
        if (type.equalsIgnoreCase("Manager")) {
            emp = new Manager(name, id, baseSalary, bonus);
        } else {
            emp = new Engineer(name, id, baseSalary, bonus);
        }

        // Display employee details
        emp.display();

        sc.close();
    }
}
