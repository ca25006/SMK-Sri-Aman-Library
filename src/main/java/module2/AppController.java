package module2;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

/**
 * CONCEPT: INHERITANCE
 * AppController is a SUBCLASS. It uses 'extends Controller' to inherit DB variables.
 */
public class AppController extends Controller {

    /**
     * CONCEPT: POLYMORPHISM (Method Overriding)
     * Takes the blueprint method 'searchBooks' from the parent Controller class
     * and implements the actual database search logic here.
     */
    @Override
    public List<Inventory> searchBooks(String searchKey) {
        
        // CONCEPT: DATA STRUCTURE
        // An ArrayList collection framework used to store dynamic rows of books
        List<Inventory> filteredList = new ArrayList<>();
        String query = "SELECT book_no, author, title, isbn, price, stock FROM books WHERE title LIKE ? OR isbn = ?";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setString(1, "%" + searchKey + "%");
            pstmt.setString(2, searchKey);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    Inventory book = new Inventory();
                    
                    // Maps database values to object variables safely
                    book.setBookNo(rs.getInt("book_no")); 
                    book.setTitle(rs.getString("title"));   
                    book.setAuthor(rs.getString("author"));
                    book.setIsbn(rs.getString("isbn"));
                    book.setPrice(rs.getDouble("price"));
                    book.setStock(rs.getInt("stock"));
                    
                    // Adds the book item to our continuous ArrayList array structure
                    filteredList.add(book);
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        }
        return filteredList;
    }
}
