import java.util.Scanner;

public class DigitSum {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number to sum its digits: ");
        int number = scanner.nextInt();
        int originalNumber = number; // Keep a copy for the final printout

        int sum = 0;

        // Loop until all digits are processed
        while (number > 0) {
            int digit = number % 10;  // Get the last digit
            sum += digit;               // Add it to the sum
            number /= 10;               // Remove the last digit
        }

        System.out.println("The sum of the digits in " + originalNumber + " is: " + sum);
        scanner.close();
    }
}