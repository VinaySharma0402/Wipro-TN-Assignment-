import java.util.Scanner;

public class Calculator {

    // Method to calculate power of integers
    public static int powerInt(int num1, int num2) {
        return (int) Math.pow(num1, num2);
    }

    // Method to calculate power of doubles
    public static double powerDouble(double num1, int num2) {
        return Math.pow(num1, num2);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Get integer input
        System.out.print("Enter integer base number: ");
        int intBase = scanner.nextInt();
        System.out.print("Enter integer exponent: ");
        int intExponent = scanner.nextInt();

        // Calculate integer power
        int intResult = powerInt(intBase, intExponent);
        System.out.println("powerInt(" + intBase + ", " + intExponent + ") = " + intResult);

        // Get double input
        System.out.print("\nEnter double base number: ");
        double doubleBase = scanner.nextDouble();
        System.out.print("Enter integer exponent: ");
        int doubleExponent = scanner.nextInt();

        // Calculate double power
        double doubleResult = powerDouble(doubleBase, doubleExponent);
        System.out.println("powerDouble(" + doubleBase + ", " + doubleExponent + ") = " + doubleResult);

        scanner.close();
    }
}
