import java.util.Scanner;

public class FloydsTriangle {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Please enter an integer number for the triangle size: ");
        int rows = scanner.nextInt();

        // The outer loop handles the number of rows
        for (int i = 1; i <= rows; i++) {
            // The inner loop handles the number of stars in each row
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            // Move to the next line after each row is printed
            System.out.println();
        }
        scanner.close();
    }
}