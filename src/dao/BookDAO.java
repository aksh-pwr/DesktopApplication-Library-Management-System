package dao;

import db.DatabaseConnection;
import model.Book;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookDAO {

    // ✅ Add Book
    public boolean addBook(Book book) {

        String sql = """
            INSERT INTO books (isbn, title, author, quantity, available)
            VALUES (?, ?, ?, ?, ?)
        """;

        try (Connection con =
                     DatabaseConnection.getInstance().getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, book.getIsbn());
            ps.setString(2, book.getTitle());
            ps.setString(3, book.getAuthor());
            ps.setInt(4, book.getQuantity());

            // available = quantity initially
            ps.setInt(5, book.getQuantity());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // ✅ Fetch All Books
    public List<Book> getAllBooks() {

        List<Book> list = new ArrayList<>();
        String sql = "SELECT * FROM books";

        try (Connection con =
                     DatabaseConnection.getInstance().getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Book b = new Book(
                        rs.getString("isbn"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getInt("quantity")
                );

                b.setId(rs.getInt("id"));
                b.setAvailable(rs.getInt("available"));
                list.add(b);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }
}
