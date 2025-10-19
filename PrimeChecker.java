import java.util.Scanner;

public class PrimeChecker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number to check if it's prime: ");
        int number = scanner.nextInt();

        boolean isPrime = true; // Assume it's prime until proven otherwise!

        // 0 and 1 are not prime numbers
        if (number <= 1) {
            isPrime = false;
        } else {
            // Check for factors from 2 up to the square root of the number
            for (int i = 2; i <= Math.sqrt(number); i++) {
                if (number % i == 0) {
                    isPrime = false; // Found a factor, so it's not prime!
                    break;           // No need to check further, let's exit the loop
                }
            }
        }

        if (isPrime) {
            System.out.println(number + " is a prime number! ✨");
        } else {
            System.out.println(number + " is not a prime number.");
        }
        
        scanner.close();
    }
}