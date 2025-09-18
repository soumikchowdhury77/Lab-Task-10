import java.util.ArrayList;

// Student class
class Student {
    private String name;
    private String grade;
    private ArrayList<String> courses;

    // Constructor
    Student(String name, String grade) {
        this.name = name;
        this.grade = grade;
        this.courses = new ArrayList<>();
    }

    // Add course
    public void addCourse(String course) {
        courses.add(course);
        System.out.println(course + " added for " + name);
    }

    // Remove course
    public void removeCourse(String course) {
        if (courses.remove(course)) {
            System.out.println(course + " removed for " + name);
        } else {
            System.out.println(course + " not found for " + name);
        }
    }

    // Display student info
    public void displayInfo() {
        System.out.println("Name: " + name + ", Grade: " + grade);
        System.out.println("Courses: " + (courses.isEmpty() ? "None" : courses));
    }
}

// Main class
public class Task10 {
    public static void main(String[] args) {
        // Create a student
        Student s1 = new Student("Alice", "A");

        // Add courses
        s1.addCourse("Math");
        s1.addCourse("Physics");
        s1.addCourse("Computer Science");

        // Display student info
        s1.displayInfo();

        // Remove a course
        s1.removeCourse("Physics");

        // Display after removal
        s1.displayInfo();
    }
}

