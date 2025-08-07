import java.sql.*;
import java.util.*;

public class BookDAO {
    static List<Book> bookList = new ArrayList<>();
    static HashMap<String, Book> bookMap = new HashMap<>();

    public static void loadBooks() {
        try (Connection conn = DBConnection.getConnection()) {
            String query = "SELECT * FROM books ORDER BY id";
            PreparedStatement stmt = conn.prepareStatement(query);
            ResultSet rs = stmt.executeQuery();
            bookList.clear();
            bookMap.clear();

            while (rs.next()) {
                Book b = new Book(
                    rs.getInt("id"),
                    rs.getString("title"),
                    rs.getString("author"),
                    rs.getString("category")
                );
                bookList.add(b);
                bookMap.put(b.title.toLowerCase(), b);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void addBook(Book b) {
        try (Connection conn = DBConnection.getConnection()) {
            String query = "INSERT INTO books VALUES (?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setInt(1, b.id);
            stmt.setString(2, b.title);
            stmt.setString(3, b.author);
            stmt.setString(4, b.category);
            stmt.executeUpdate();
            System.out.println("Book added successfully.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Binary Search by ID
    public static Book searchByID(int id) {
        int left = 0, right = bookList.size() - 1;
        while (left <= right) {
            int mid = (left + right) / 2;
            Book midBook = bookList.get(mid);
            if (midBook.id == id) return midBook;
            else if (midBook.id < id) left = mid + 1;
            else right = mid - 1;
        }
        return null;
    }

    // HashMap search by title
    public static Book searchByTitle(String title) {
        return bookMap.get(title.toLowerCase());
    }

    public static void displayAll() {
        for (Book b : bookList) {
            System.out.println(b.id + " | " + b.title + " | " + b.author + " | " + b.category);
        }
    }
}
