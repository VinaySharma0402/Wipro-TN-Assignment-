import java.util.Scanner;

public class FormatOutput {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter company name: ");
        String company = sc.nextLine();
        System.out.print("Enter location: ");
        String location = sc.nextLine();
        System.out.println(company + " Technologies " + location);
    }
}
