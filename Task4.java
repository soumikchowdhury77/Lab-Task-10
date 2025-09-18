// Circle.java
class Circle {
    // Attribute
    private double radius;

    // Constructor
    Circle(double radius) {
        this.radius = radius;
    }

    // Getter and Setter for radius
    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    // Method to calculate area
    public double getArea() {
        return Math.PI * radius * radius;
    }

    // Method to calculate circumference
    public double getCircumference() {
        return 2 * Math.PI * radius;
    }
}

// Main class
public class Task4 {
    public static void main(String[] args) {
        // Create a circle object
        Circle circle = new Circle(7);

        // Print area and circumference
        System.out.println("Radius: " + circle.getRadius());
        System.out.println("Area: " + circle.getArea());
        System.out.println("Circumference: " + circle.getCircumference());

        // Modify radius using setter
        circle.setRadius(10);

        // Print updated values
        System.out.println("\nAfter modifying radius:");
        System.out.println("Radius: " + circle.getRadius());
        System.out.println("Area: " + circle.getArea());
        System.out.println("Circumference: " + circle.getCircumference());
    }
}
