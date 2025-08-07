import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BookDAO.loadBooks();

        while (true) {
            System.out.println("\n=== Library Book Finder ===");
            System.out.println("1. Add Book");
            System.out.println("2. View All Books");
            System.out.println("3. Search by ID");
            System.out.println("4. Search by Title");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");
            int opt = sc.nextInt();
            sc.nextLine();

            switch (opt) {
                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt(); sc.nextLine();
                    System.out.print("Enter Title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter Author: ");
                    String author = sc.nextLine();
                    System.out.print("Enter Category: ");
                    String category = sc.nextLine();
                    BookDAO.addBook(new Book(id, title, author, category));
                    BookDAO.loadBooks(); // reload after insert
                    break;

                case 2:
                    BookDAO.displayAll();
                    break;

                case 3:
                    System.out.print("Enter Book ID: ");
                    int searchID = sc.nextInt();
                    Book foundID = BookDAO.searchByID(searchID);
                    if (foundID != null)
                        System.out.println("Found: " + foundID.title);
                    else
                        System.out.println("Not found.");
                    break;

                case 4:
                    System.out.print("Enter Title: ");
                    String searchTitle = sc.nextLine();
                    Book foundTitle = BookDAO.searchByTitle(searchTitle);
                    if (foundTitle != null)
                        System.out.println("Found: " + foundTitle.title + " by " + foundTitle.author);
                    else
                        System.out.println("Not found.");
                    break;

                case 5:
                    return;

                default:
                    System.out.println("Invalid option!");
            }
        }
    }
}
