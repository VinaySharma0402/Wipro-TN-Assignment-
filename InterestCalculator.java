import java.util.Scanner;

public class InterestCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take gender input
        System.out.print("Enter gender (Male/Female): ");
        String gender = sc.nextLine();

        // Take age input
        System.out.print("Enter age: ");
        int age = sc.nextInt();

        String interestRate = "";

        // Determine interest rate based on gender and age
        if (gender.equalsIgnoreCase("Female")) {
            if (age >= 1 && age <= 58) {
                interestRate = "8.2%";
            } else if (age >= 59 && age <= 100) {
                interestRate = "9.2%";
            }
        } else if (gender.equalsIgnoreCase("Male")) {
            if (age >= 1 && age <= 58) {
                interestRate = "8.4%";
            } else if (age >= 59 && age <= 100) {
                interestRate = "10.5%";
            }
        }

        // Print result or handle invalid input
        if (!interestRate.isEmpty()) {
            System.out.println("Interest Rate: " + interestRate);
        } else {
            System.out.println("Invalid age or gender provided.");
        }

        sc.close();
    }
}
