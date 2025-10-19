import java.util.Scanner;

public class NumberChecks_B {
     public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // --- Part B: Check for Same Last Digit ---
        System.out.print("Enter the first non-negative integer: ");
        int num1 = scanner.nextInt();
        System.out.print("Enter the second non-negative integer: ");
        int num2 = scanner.nextInt();

        // The last digit is found using the modulo (%) operator
        if (num1 % 10 == num2 % 10) {
            System.out.println("Result: true (They have the same last digit)");
        } else {
            System.out.println("Result: false (They have different last digits)");
        }
        
        scanner.close();
    }
}

