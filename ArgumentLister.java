import java.util.Scanner;

public class ArgumentLister {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter values separated by spaces: ");
        String input = sc.nextLine();

        // Trim and check if empty
        if (input.trim().isEmpty()) {
            System.out.println("No Values");
        } else {
            // Replace spaces with commas for output format
            String result = input.trim().replaceAll("\\s+", ",");
            System.out.println(result);
        }

        sc.close();
    }
}
