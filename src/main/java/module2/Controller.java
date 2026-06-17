package module2;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.DefaultTableModel;
import javax.swing.JOptionPane;

/**
 * CONCEPT: ABSTRACTION (Abstract Class)
 * This class cannot be instantiated using 'new'. It acts as a master blueprint.
 */
public abstract class Controller {
    
    // Database connection details shared with child class
    protected final String url = "jdbc:mysql://localhost:3306/smk_sri_aman_library";
    protected final String user = "root";
    protected final String password = ""; 

    // CONCEPT: ABSTRACTION (Abstract Method blueprint)
    // No code body here. The Subclass (AppController) MUST implement the code logic.
    public abstract List<Inventory> searchBooks(String searchKey);

    // =========================================================================
    // SHARED CRUD METHODS
    // =========================================================================
    public void displayInventoryToTable(javax.swing.JTable tblBook) {
        String query = "SELECT book_no, author, title, isbn, price, stock FROM books";
        DefaultTableModel model = (DefaultTableModel) tblBook.getModel();
        model.setRowCount(0); 

        try (Connection conn = DriverManager.getConnection(url, user, password);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                Object[] row = { 
                    rs.getInt("book_no"), 
                    rs.getString("author"), 
                    rs.getString("title"), 
                    rs.getString("isbn"), 
                    rs.getDouble("price"), 
                    rs.getInt("stock") 
                };
                model.addRow(row);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public boolean addBook(Inventory book) {
        String query = "INSERT INTO books (title, author, isbn, price, stock) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setString(1, book.getTitle());
            pstmt.setString(2, book.getAuthor());
            pstmt.setString(3, book.getIsbn());
            pstmt.setDouble(4, book.getPrice());
            pstmt.setInt(5, book.getStock());
            pstmt.executeUpdate();
            return true; 
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }

    public boolean updateBook(Inventory book) {
        String query = "UPDATE books SET title = ?, author = ?, isbn = ?, price = ?, stock = ? WHERE book_no = ?";
        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setString(1, book.getTitle());
            pstmt.setString(2, book.getAuthor());
            pstmt.setString(3, book.getIsbn());
            pstmt.setDouble(4, book.getPrice());
            pstmt.setInt(5, book.getStock());
            pstmt.setInt(6, book.getBookNo());
            return pstmt.executeUpdate() > 0; 
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }

    public boolean deleteBook(int bookNo) {
        String query = "DELETE FROM books WHERE book_no = ?";
        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setInt(1, bookNo);
            return pstmt.executeUpdate() > 0;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }

    public Inventory findBookLocation(String searchKey) {
        String query = "SELECT aisle, row FROM books WHERE title LIKE ? OR isbn = ?";
        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setString(1, "%" + searchKey + "%");
            pstmt.setString(2, searchKey);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    Inventory item = new Inventory();
                    item.setAisle(rs.getString("aisle"));
                    item.setRow(rs.getString("row"));
                    return item; 
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        }
        return null; 
    }

    public boolean updateLocation(Inventory item) {
        String query = "UPDATE books SET aisle = ?, row = ? WHERE title LIKE ? OR isbn = ?";
        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setString(1, item.getAisle());
            pstmt.setString(2, item.getRow());
            pstmt.setString(3, "%" + item.getSearchKey() + "%");
            pstmt.setString(4, item.getSearchKey());
            return pstmt.executeUpdate() > 0; 
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }
}