package module1;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LibraryDatabase implements Storable {
    
    private static final String URL = "jdbc:mysql://localhost:3306/smk_sri_aman_library";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    @Override
    public void addUser(UserRecord user) {
        String sql = "INSERT INTO users (user_id, full_name, email, account_role, account_status, password) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, user.getUserId());
            stmt.setString(2, user.getFullName());
            stmt.setString(3, user.getEmail());
            stmt.setString(4, user.getAccountRole());
            stmt.setString(5, user.getAccountStatus());
            stmt.setString(6, user.getPassword()); 
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<UserRecord> executeQuery(String query, String filter) {
        List<UserRecord> results = new ArrayList<>();
        String sql = "SELECT * FROM users WHERE (user_id LIKE ? OR full_name LIKE ?)";
        if (!filter.equals("All Roles")) {
            sql += " AND account_role = ?";
        }
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            String searchPattern = "%" + query + "%";
            stmt.setString(1, searchPattern);
            stmt.setString(2, searchPattern);
            if (!filter.equals("All Roles")) {
                String dbRole = filter.equals("Student Only") ? "Student" : "Librarian";
                stmt.setString(3, dbRole);
            }
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                String id = rs.getString("user_id");
                String name = rs.getString("full_name");
                String email = rs.getString("email");
                String role = rs.getString("account_role");
                String status = rs.getString("account_status");
                String pass = rs.getString("password");
               
                int books = rs.getInt("books_borrowed");
                int visits = rs.getInt("library_visits");
                int late = rs.getInt("days_late");
                
                UserRecord user;
                if (role.equals("Librarian")) {
                    user = new LibrarianUser(id, name, email, status, pass);
                } else {
                    user = new StudentUser(id, name, email, status, pass);
                }

                user.setBooksBorrowed(books);
                user.setLibraryVisits(visits);
                user.setDaysLate(late);
                
                results.add(user);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return results;
    }

    public void updateUserData(String id, String role, String email, String status) {
        String sql = "UPDATE users SET account_role = ?, email = ?, account_status = ? WHERE user_id = ?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, role);
            stmt.setString(2, email);
            stmt.setString(3, status);
            stmt.setString(4, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void resetPassword(String id, String newPassword) {
        String sql = "UPDATE users SET password = ? WHERE user_id = ?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, newPassword);
            stmt.setString(2, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public boolean checkUserEmail(String email) {
        String sql = "SELECT * FROM users WHERE email = ?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, email);
            ResultSet rs = stmt.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    
    public void saveTopsisResult(String id, double score) {
        String sql = "UPDATE users SET topsis_score = ? WHERE user_id = ?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setDouble(1, score);
            stmt.setString(2, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public UserRecord validateLogin(String id, String password) {
        String sql = "SELECT * FROM users WHERE user_id = ? AND password = ?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, id);
            stmt.setString(2, password);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                String name = rs.getString("full_name");
                String email = rs.getString("email");
                String role = rs.getString("account_role");
                String status = rs.getString("account_status");
                
                if (role.equals("Librarian")) {
                    return new LibrarianUser(id, name, email, status, password);
                } else {
                    return new StudentUser(id, name, email, status, password);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}