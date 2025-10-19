import java.util.Scanner;

public class Welcome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Taking input from user
        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        // Display welcome message
        System.out.println("Welcome " + name);

        sc.close();
    }
}
