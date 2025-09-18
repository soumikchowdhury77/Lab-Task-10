// Employee.java
class Employee {
    // Attributes
    private String name;
    private String jobTitle;
    private double salary;

    // Constructor
    Employee(String name, String jobTitle, double salary) {
        this.name = name;
        this.jobTitle = jobTitle;
        this.salary = salary;
    }

    // Method to calculate annual salary
    public double getAnnualSalary() {
        return salary * 12;
    }

    // Method to update salary
    public void updateSalary(double newSalary) {
        this.salary = newSalary;
        System.out.println("Salary updated to: " + salary);
    }

    // Method to display employee info
    public void displayInfo() {
        System.out.println("Name: " + name + ", Job Title: " + jobTitle + ", Monthly Salary: " + salary);
    }
}

// Main class
public class Task6 {
    public static void main(String[] args) {
        // Create an employee
        Employee emp1 = new Employee("Alice", "Software Engineer", 5000);

        // Display info
        emp1.displayInfo();
        System.out.println("Annual Salary: " + emp1.getAnnualSalary());

        // Update salary
        emp1.updateSalary(6000);

        // Display updated info
        emp1.displayInfo();
        System.out.println("Annual Salary: " + emp1.getAnnualSalary());
    }
}

