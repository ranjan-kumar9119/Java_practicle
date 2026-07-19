import java.util.Scanner;

class Student {
    // Private variables (encapsulation)
    private String name;
    private int score;

    // Setter methods
    public void setName(String name) {
        this.name = name;
    }

    public void setScore(int score) {
        this.score = score;
    }

    // Getter methods
    public String getName() {
        return name;
    }

    public int getScore() {
        return score;
    }

    // Method to determine grade
    public String getGrade() {
        if (score >= 90) {
            return "A";
        } else if (score >= 80) {
            return "B";
        } else if (score >= 70) {
            return "C";
        } else if (score >= 60) {
            return "D";
        } else {
            return "F";
        }
    }
}

public class experiments13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read input
        String name = sc.next();
        int score = sc.nextInt();

        // Create Student object
        Student s = new Student();
        s.setName(name);
        s.setScore(score);

        System.out.println(s.getName() + " " + s.getGrade());
        sc.close();
    }
}