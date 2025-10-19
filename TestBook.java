import java.util.Scanner;

public class TestBook {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Author Name: ");
        String authorName = sc.nextLine();

        System.out.print("Enter Author Email: ");
        String authorEmail = sc.nextLine();

        System.out.print("Enter Author Gender (M/F): ");
        char authorGender = sc.next().charAt(0);

        Author author = new Author(authorName, authorEmail, authorGender);

        sc.nextLine(); 
        System.out.print("Enter Book Name: ");
        String bookName = sc.nextLine();

        System.out.print("Enter Book Price: ");
        double bookPrice = sc.nextDouble();

        System.out.print("Enter Quantity in Stock: ");
        int qty = sc.nextInt();

        Book book = new Book(bookName, author, bookPrice, qty);

        System.out.println("\nBook Details:");
        System.out.println(book);

        System.out.println("\n--- Accessing details using getters ---");
        System.out.println("Book Name: " + book.getName());
        System.out.println("Book Price: $" + book.getPrice());
        System.out.println("Author Name: " + book.getAuthor().getName());
        System.out.println("Author Email: " + book.getAuthor().getEmail());

        sc.close();
    }
}
