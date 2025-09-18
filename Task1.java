class Person {
    // Attributes
    String name;
    int age;

    // Constructor
    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Method to display details
    void displayInfo() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
}

// Main class
public class Task1 {
    public static void main(String[] args) {
        // Create two Person objects using constructor
        Person person1 = new Person("Shaidul", 21);
        Person person2 = new Person("Arefin", 30);

        // Print details
        person1.displayInfo();
        person2.displayInfo();
    }
}
