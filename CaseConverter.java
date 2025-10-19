import java.util.Scanner;

public class CaseConverter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take a character input from user
        System.out.print("Enter a character: ");
        char ch = sc.next().charAt(0);

        // Check case and convert
        if (Character.isLowerCase(ch)) {
            char upperCaseChar = Character.toUpperCase(ch);
            System.out.println(ch + " -> " + upperCaseChar);
        } else if (Character.isUpperCase(ch)) {
            char lowerCaseChar = Character.toLowerCase(ch);
            System.out.println(ch + " -> " + lowerCaseChar);
        } else {
            System.out.println("The character is not an alphabet.");
        }

        sc.close();
    }
}
