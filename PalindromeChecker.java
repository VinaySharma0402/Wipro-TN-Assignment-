import java.util.Scanner;

public class PalindromeChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number to check: ");
        int number = sc.nextInt();

        int originalNumber = number; // Save the original number
        int reversedNumber = 0;

        // Reverse the number
        while (number != 0) {
            int remainder = number % 10;              // Get last digit
            reversedNumber = reversedNumber * 10 + remainder; // Append to reversed number
            number = number / 10;                     // Remove last digit
        }

        // Check if palindrome
        if (originalNumber == reversedNumber) {
            System.out.println(originalNumber + " is a palindrome");
        } else {
            System.out.println(originalNumber + " is not a palindrome");
        }

        sc.close();
    }
}
