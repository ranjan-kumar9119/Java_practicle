import java.util.*;

// Custom Exceptions
class MaxCourseLimitException extends Exception {
    public MaxCourseLimitException(String msg) {
        super(msg);
    }
}

class CourseAlreadyEnrolledException extends Exception {
    public CourseAlreadyEnrolledException(String msg) {
        super(msg);
    }
}

class PrerequisiteNotMetException extends Exception {
    public PrerequisiteNotMetException(String msg) {
        super(msg);
    }
}

class InvalidDataException extends Exception {
    public InvalidDataException(String msg) {
        super(msg);
    }
}

// Course class
class Course {
    String courseId;
    List<String> prerequisites;

    public Course(String courseId, List<String> prerequisites) {
        this.courseId = courseId;
        this.prerequisites = prerequisites;
    }
}

// Student class
class Student {
    String studentId;
    List<String> completedCourses;
    List<String> enrolledCourses;

    public Student(String studentId, List<String> completed, List<String> enrolled) {
        this.studentId = studentId;
        this.completedCourses = completed;
        this.enrolledCourses = enrolled;
    }

    public void enroll(Course course)
            throws MaxCourseLimitException, CourseAlreadyEnrolledException,
                   PrerequisiteNotMetException, InvalidDataException {

        if (studentId == null || studentId.isEmpty() ||
            course.courseId == null || course.courseId.isEmpty()) {
            throw new InvalidDataException("Invalid student or course ID");
        }

        if (enrolledCourses.size() >= 3) {
            throw new MaxCourseLimitException("Maximum course limit reached");
        }

        if (enrolledCourses.contains(course.courseId)) {
            throw new CourseAlreadyEnrolledException(
                    "Student already enrolled in " + course.courseId);
        }

        for (String pre : course.prerequisites) {
            if (!completedCourses.contains(pre)) {
                throw new PrerequisiteNotMetException(
                        "Prerequisites not met for course " + course.courseId);
            }
        }

        enrolledCourses.add(course.courseId);
    }
}

public class experiments21 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < n; i++) {
            try {
                String studentId = sc.nextLine();
                String courseId = sc.nextLine();

                String preLine = sc.nextLine();
                List<String> prerequisites = preLine.equals("NONE")
                        ? new ArrayList<>()
                        : Arrays.asList(preLine.split(" "));

                String completedLine = sc.nextLine();
                List<String> completed = completedLine.equals("NONE")
                        ? new ArrayList<>()
                        : Arrays.asList(completedLine.split(" "));

                String enrolledLine = sc.nextLine();
                List<String> enrolled = enrolledLine.equals("NONE")
                        ? new ArrayList<>()
                        : new ArrayList<>(Arrays.asList(enrolledLine.split(" ")));

                Student student = new Student(studentId, completed, enrolled);
                Course course = new Course(courseId, prerequisites);

                student.enroll(course);

                System.out.println(
                        "Enrollment successful for " + studentId + " in " + courseId);

            } catch (Exception e) {
                System.out.println("Exception: " + e.getMessage());
            }
        }

        sc.close();
    }
}
