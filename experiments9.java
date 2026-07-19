import java.util.Scanner;

class Student {
    String name;
    int roll;
    int m1, m2, m3;

    // Method to calculate average
    double average() {
        return (m1 + m2 + m3) / 3.0;
    }
}

public class experiments9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Number of students
        int N = sc.nextInt();

        Student topStudent = null;
        double maxAvg = -1;

        for (int i = 0; i < N; i++) {
            Student s = new Student();

            // Read student details
            s.name = sc.next();
            s.roll = sc.nextInt();
            s.m1 = sc.nextInt();
            s.m2 = sc.nextInt();
            s.m3 = sc.nextInt();

            double avg = s.average();

            // Check highest average
            if (avg > maxAvg) {
                maxAvg = avg;
                topStudent = s;
            }
        }

        // Print name of student with highest average
        System.out.println(topStudent.name);

        sc.close();
    }
}
