import java.time.LocalDate;
import java.time.Period;

// Employee class
class Employee {
    private String name;
    private double salary;
    private LocalDate hireDate;

    // Constructor
    Employee(String name, double salary, LocalDate hireDate) {
        this.name = name;
        this.salary = salary;
        this.hireDate = hireDate;
    }

    // Method to calculate years of service
    public int getYearsOfService() {
        LocalDate currentDate = LocalDate.now();
        return Period.between(hireDate, currentDate).getYears();
    }

    // Display employee info
    public void displayInfo() {
        System.out.println("Name: " + name + ", Salary: " + salary + ", Hire Date: " + hireDate);
        System.out.println("Years of Service: " + getYearsOfService());
    }
}

// Main class
public class Task9 {
    public static void main(String[] args) {
        // Example employee hired on 2018-05-10
        Employee emp1 = new Employee("Alice", 50000, LocalDate.of(2018, 5, 10));

        emp1.displayInfo();
    }
}

