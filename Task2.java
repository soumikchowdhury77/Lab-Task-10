// Dog.java
class Dog {
    // Attributes
    private String name;
    private String breed;

    // Constructor
    Dog(String name, String breed) {
        this.name = name;
        this.breed = breed;
    }

    // Setter methods
    public void setName(String name) {
        this.name = name;
    }

    public void setBreed(String breed) {
        this.breed = breed;
    }

    // Method to display details
    public void displayInfo() {
        System.out.println("Name: " + name + ", Breed: " + breed);
    }
}

// Main class
public class Task2 {
    public static void main(String[] args) {
        // Create two Dog objects
        Dog dog1 = new Dog("Tommy", "Bulldog");
        Dog dog2 = new Dog("Lucy", "Beagle");

        dog1.setName("Max");
        dog1.setBreed("German Shepherd");

        dog2.setName("Bella");
        dog2.setBreed("Labrador");

        dog1.displayInfo();
        dog2.displayInfo();
    }
}
