import java.sql.*;
import java.util.Scanner;

public class LibraryManagement {
    static final String URL = "jdbc:mysql://localhost:3306/library_db";
    static final String USER = "root";
    static final String PASS = "your_password";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try (Connection conn = DriverManager.getConnection(URL, USER, PASS)) {
            while (true) {
                System.out.println("\n--- Library Management System ---");
                System.out.println("1. View All Books\n2. Add Book\n3. Issue Book\n4. Exit");
                System.out.print("Choose option: ");
                int choice = sc.nextInt();
                sc.nextLine();

                if (choice == 1) {
                    Statement stmt = conn.createStatement();
                    ResultSet rs = stmt.executeQuery("SELECT * FROM books");
                    while (rs.next()) {
                        System.out.println(rs.getInt("book_id") + " | " + rs.getString("title") + 
                                           " | " + rs.getString("author") + " | Issued: " + rs.getBoolean("is_issued"));
                    }
                } else if (choice == 2) {
                    System.out.print("Enter Book Title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter Author: ");
                    String author = sc.nextLine();
                    PreparedStatement ps = conn.prepareStatement("INSERT INTO books (title, author) VALUES (?, ?)");
                    ps.setString(1, title);
                    ps.setString(2, author);
                    ps.executeUpdate();
                    System.out.println("Book added successfully!");
                } else if (choice == 3) {
                    System.out.print("Enter Book ID to issue: ");
                    int id = sc.nextInt();
                    PreparedStatement ps = conn.prepareStatement("UPDATE books SET is_issued = TRUE WHERE book_id = ?");
                    ps.setInt(1, id);
                    ps.executeUpdate();
                    System.out.println("Book issued successfully!");
                } else if (choice == 4) {
                    break;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        sc.close();
    }
}
