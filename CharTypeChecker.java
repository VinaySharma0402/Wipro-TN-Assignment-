import java.util.Scanner;

public class CharTypeChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take one character input from user
        System.out.print("Enter a character: ");
        char ch = sc.next().charAt(0);

        // Check if the character is an alphabet (A–Z or a–z)
        if ((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z')) {
            System.out.println("'" + ch + "' is an Alphabet");
        }
        // Check if the character is a digit (0–9)
        else if (ch >= '0' && ch <= '9') {
            System.out.println("'" + ch + "' is a Digit");
        }
        // Otherwise, it's a special character
        else {
            System.out.println("'" + ch + "' is a Special Character");
        }

    }
}
