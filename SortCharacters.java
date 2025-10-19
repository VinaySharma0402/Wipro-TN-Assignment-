import java.util.Scanner;

public class SortCharacters {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the first character: ");
        char char1 = scanner.next().charAt(0);

        System.out.print("Enter the second character: ");
        char char2 = scanner.next().charAt(0);

        // Compare ASCII values to determine order
        if (char1 > char2) {
            System.out.println("In alphabetical order: " + char2 + "," + char1);
        } else {
            System.out.println("In alphabetical order: " + char1 + "," + char2);
        }

        scanner.close();
    }
}
