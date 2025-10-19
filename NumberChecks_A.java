import java.util.Scanner;

public class NumberChecks_A {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //Part A: Check for Positive, Negative, or Zero
        System.out.print("Enter an integer to check its sign: ");
        int number = scanner.nextInt();

        if (number > 0) {
            System.out.println(number + " is Positive.");
        } else if (number < 0) {
            System.out.println(number + " is Negative.");
        } else {
            System.out.println("The number is Zero.");
        }
    }
}
