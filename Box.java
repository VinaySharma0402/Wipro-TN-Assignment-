public class Box {
    // Instance variables for the dimensions
    private double width;
    private double height;
    private double depth;

    // Parameterized constructor to initialize the dimensions
    public Box(double width, double height, double depth) {
        this.width = width;
        this.height = height;
        this.depth = depth;
    }

    // Method to calculate and return the volume
    public double getVolume() {
        return width * height * depth;
    }

    // Main method to test the Box class
    public static void main(String[] args) {
        // Create an object (an instance) of the Box class
        Box myBox = new Box(10.0, 5.0, 3.0);

        // Call the getVolume() method on the object and print the result
        double volume = myBox.getVolume();
        System.out.println("The volume of the box is: " + volume); // Expected: 150.0
    }
}