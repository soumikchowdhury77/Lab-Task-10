// TrafficLight.java
class TrafficLight {
    // Attributes
    private String color;
    private int duration; // in seconds

    // Constructor
    TrafficLight(String color, int duration) {
        this.color = color;
        this.duration = duration;
    }

    // Method to change color
    public void changeColor(String newColor, int newDuration) {
        this.color = newColor;
        this.duration = newDuration;
        System.out.println("Traffic light changed to " + color + " for " + duration + " seconds.");
    }

    // Check if light is red
    public boolean isRed() {
        return color.equalsIgnoreCase("Red");
    }

    // Check if light is green
    public boolean isGreen() {
        return color.equalsIgnoreCase("Green");
    }

    // Display current state
    public void displayInfo() {
        System.out.println("Current Color: " + color + ", Duration: " + duration + " seconds.");
    }
}

// Main class
public class Task8 {
    public static void main(String[] args) {
        // Create a traffic light object
        TrafficLight light = new TrafficLight("Red", 30);

        // Display initial state
        light.displayInfo();

        // Check color
        System.out.println("Is Red? " + light.isRed());
        System.out.println("Is Green? " + light.isGreen());

        // Change to green
        light.changeColor("Green", 45);

        // Check again
        light.displayInfo();
        System.out.println("Is Red? " + light.isRed());
        System.out.println("Is Green? " + light.isGreen());
    }
}
