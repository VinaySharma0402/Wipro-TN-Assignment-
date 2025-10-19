import java.util.Scanner;

public class NumberReverser {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number to reverse: ");
        int number = scanner.nextInt();
        int originalNumber = number;

        int reversedNumber = 0;

        while (number != 0) {
            int digit = number % 10;
            // This is the magic trick: build the new number!
            reversedNumber = reversedNumber * 10 + digit;
            number /= 10;
        }

        System.out.println("The reverse of " + originalNumber + " is: " + reversedNumber);
        scanner.close();
    }
}