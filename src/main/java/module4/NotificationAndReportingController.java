package module4;

import java.util.ArrayList;
import java.util.List;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 * 
 * @author adzim
 */
public class NotificationAndReportingController {

    // Database Connection Parameters
    private static final String URL = "jdbc:mysql://localhost:3306/smk_sri_aman_library";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    /**
     * Fetches data from multiple tables using INNER JOIN and populates the UI JTable
     */
    public void loadStudentTableData(javax.swing.JTable targetTable) {
        javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) targetTable.getModel();

        // Clear out old static design rows before inserting live data
        model.setRowCount(0); 

        String query = "SELECT u.user_id, b.isbn, u.full_name, b.borrow_date, b.due_date " +
                       "FROM borrow_records b " +
                       "INNER JOIN users u ON b.user_id = u.user_id " +
                       "WHERE u.account_role = 'Student'";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                String userId     = rs.getString("user_id");
                String isbn       = rs.getString("isbn"); 
                String name       = rs.getString("full_name");
                String borrowDate = rs.getString("borrow_date");
                String dueDate    = rs.getString("due_date");

                // Adds rows in the exact sequence matching your JTable headers layout view
                model.addRow(new Object[]{userId, isbn, name, borrowDate, dueDate});
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Database Error: " + e.getMessage(), 
                                          "Connection Failure", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
    
    // =====================================================================================
    // REPORT METHODS SECTION
    // =====================================================================================
    
    /**
     * Method to display report data
     */
    public void fetchAndDisplayReportMessage(String userId, javax.swing.JComboBox<String> reportIdDb, javax.swing.JTextPane txtReportDb, javax.swing.JTextField reportDateDb, java.awt.Component parentComponent) {
        String selectedReportNum = (reportIdDb.getSelectedItem() != null) ? reportIdDb.getSelectedItem().toString() : "";

        if (selectedReportNum.isEmpty() || selectedReportNum.equals("No Reports Available") || selectedReportNum.equals("No Reports")) {
            txtReportDb.setText("No Report selected.");
            reportDateDb.setText("");
            return;
        }

        String query = "SELECT report_message, report_date FROM report WHERE user_id = ? AND report_num = ?";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, userId);
            stmt.setString(2, selectedReportNum);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    txtReportDb.setText(rs.getString("report_message"));
                    reportDateDb.setText(rs.getString("report_date")); 
                } else {
                    txtReportDb.setText("No record data found.");
                    reportDateDb.setText("");
                }
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(parentComponent, "Failed to load report data:\n" + e.getMessage(),
                                          "Database Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
    
    /**
     * Retrieve list in combobox report
     */
    public void populateStudentReportComboBox(String userId, javax.swing.JComboBox<String> reportIdDb) {
        reportIdDb.removeAllItems();

        String query = "SELECT report_num FROM report WHERE user_id = ?";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, userId);

            try (ResultSet rs = stmt.executeQuery()) {
                boolean hasReports = false;
                while (rs.next()) {
                    String rNum = rs.getString("report_num");
                    reportIdDb.addItem(rNum); 
                    hasReports = true;
                }

                if (!hasReports) {
                    reportIdDb.addItem("No Reports");
                }
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Failed to load drop-down report numbers:\n" + e.getMessage(),
                                          "Database Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    /**
     * To create report and save to db
     */
    public void saveNewReport(Report report, java.awt.Component parentComponent) {
        if (report.getReportMessage().trim().isEmpty()) {
            JOptionPane.showMessageDialog(parentComponent, "Report message cannot be empty!", "Validation Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String nextReportNum = "REP101"; 
        String findMaxQuery = "SELECT report_num FROM report ORDER BY report_id DESC LIMIT 1";
        String insertQuery = "INSERT INTO report (user_id, report_num, report_message, report_date) VALUES (?, ?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD)) {

            try (PreparedStatement stmtMax = conn.prepareStatement(findMaxQuery);
                 ResultSet rs = stmtMax.executeQuery()) {
                if (rs.next()) {
                    String lastNumStr = rs.getString("report_num"); 
                    int num = Integer.parseInt(lastNumStr.replace("REP", ""));
                    nextReportNum = "REP" + (num + 1); 
                }
            }

            report.setReportNum(nextReportNum);

            try (PreparedStatement stmtInsert = conn.prepareStatement(insertQuery)) {
                stmtInsert.setString(1, report.getStudentId()); 
                stmtInsert.setString(2, report.getReportNum());
                stmtInsert.setString(3, report.getReportMessage().trim());
                stmtInsert.setDate(4, java.sql.Date.valueOf(report.getReportDate())); 

                int rowsAffected = stmtInsert.executeUpdate();
                if (rowsAffected > 0) {
                    JOptionPane.showMessageDialog(parentComponent, "New Report (" + report.getReportNum() + ") saved successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                }
            }

        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(parentComponent, "Invalid Date Format entered! Please ensure it matches YYYY-MM-DD exactly.", "Format Error", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(parentComponent, "Failed to save new report:\n" + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
    
    /**
     * Updates an existing report message in the database using the Report model object
     */
    public void updateExistingReport(Report report, java.awt.Component parentComponent) {
        if (report.getReportMessage().trim().isEmpty()) {
            JOptionPane.showMessageDialog(parentComponent, "Report message cannot be empty!", "Validation Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String query = "UPDATE report SET report_message = ? WHERE user_id = ? AND report_num = ?";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, report.getReportMessage().trim());
            stmt.setString(2, report.getStudentId());
            stmt.setString(3, report.getReportNum()); 

            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected > 0) {
                JOptionPane.showMessageDialog(parentComponent, "Report " + report.getReportNum() + " updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(parentComponent, "No records were updated.", "Warning", JOptionPane.WARNING_MESSAGE);
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(parentComponent, "Failed to update report:\n" + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    /**
     * Deletes a specific report from the database based on User ID and Report ID
     */
    public void deleteSelectedReport(String userId, String reportNum, java.awt.Component parentComponent) {
        int confirm = JOptionPane.showConfirmDialog(parentComponent, 
                "Are you sure you want to permanently delete Report " + reportNum + "?", 
                "Confirm Deletion", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);

        if (confirm != JOptionPane.YES_OPTION) {
            return; 
        }

        String query = "DELETE FROM report WHERE user_id = ? AND report_num = ?";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, userId);
            stmt.setString(2, reportNum);

            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected > 0) {
                JOptionPane.showMessageDialog(parentComponent, "Report " + reportNum + " deleted successfully!", "Deleted", JOptionPane.INFORMATION_MESSAGE);
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(parentComponent, "Failed to delete report:\n" + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
    
    // =====================================================================================
    // NEW NOTIFICATION SYSTEM OPERATIONS METHODS SECTION
    // =====================================================================================
    
    public String fetchStudentEmail(String userId) {
        String email = "";
        String query = "SELECT email FROM users WHERE user_id = ?";
        
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement stmt = conn.prepareStatement(query)) {
            
            stmt.setString(1, userId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    email = rs.getString("email");
                }
            }
        } catch (SQLException e) {
            System.err.println("Error fetching student email: " + e.getMessage());
        }
        return email;
    }
    
    // =====================================================================================
    // NOTIFICATION METHODS SECTION
    // =====================================================================================
    
    /**
     * Method to display notification data
     */
    public void fetchAndDisplayNotificationMessage(String userId, javax.swing.JComboBox<String> notificationIdDb, javax.swing.JTextPane txtNotificationDb, javax.swing.JTextField notificationDateDb, java.awt.Component parentComponent) {
        String selectedNotificationNum = (notificationIdDb.getSelectedItem() != null) ? notificationIdDb.getSelectedItem().toString() : "";

        if (selectedNotificationNum.isEmpty() || selectedNotificationNum.equals("No Notifications Available") || selectedNotificationNum.equals("No Notifications")) {
            txtNotificationDb.setText("No Notification selected.");
            notificationDateDb.setText("");
            return;
        }

        String query = "SELECT notification_message, notification_date FROM notification WHERE user_id = ? AND notification_num = ?";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, userId);
            stmt.setString(2, selectedNotificationNum);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    txtNotificationDb.setText(rs.getString("notification_message"));
                    notificationDateDb.setText(rs.getString("notification_date")); 
                } else {
                    txtNotificationDb.setText("No record data found.");
                    notificationDateDb.setText("");
                }
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(parentComponent, "Failed to load notification data:\n" + e.getMessage(),
                                          "Database Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
    
    /**
     * Retrieve list in combobox notification
     */
    public void populateStudentNotificationComboBox(String userId, javax.swing.JComboBox<String> notificationIdDb) {
        notificationIdDb.removeAllItems();

        String query = "SELECT notification_num FROM notification WHERE user_id = ?";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, userId);

            try (ResultSet rs = stmt.executeQuery()) {
                boolean hasNotifications = false;
                while (rs.next()) {
                    String nNum = rs.getString("notification_num");
                    notificationIdDb.addItem(nNum); 
                    hasNotifications = true;
                }

                if (!hasNotifications) {
                    notificationIdDb.addItem("No Notifications");
                }
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Failed to load drop-down notification numbers:\n" + e.getMessage(),
                                          "Database Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    /**
     * To create notification and save to db
     */
    public void saveNewNotification(Notification notification, java.awt.Component parentComponent) {
        if (notification.getNotificationMessage().trim().isEmpty()) {
            JOptionPane.showMessageDialog(parentComponent, "Notification message cannot be empty!", "Validation Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String nextNotificationNum = "NOTIF-01"; 
        String findMaxQuery = "SELECT notification_num FROM notification ORDER BY notification_id DESC LIMIT 1";
        String insertQuery = "INSERT INTO notification (user_id, notification_num, notification_message, notification_date) VALUES (?, ?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD)) {

            try (PreparedStatement stmtMax = conn.prepareStatement(findMaxQuery);
                 ResultSet rs = stmtMax.executeQuery()) {
                if (rs.next()) {
                    String lastNumStr = rs.getString("notification_num"); 
                    int num = Integer.parseInt(lastNumStr.replace("NOTIF-", ""));
                    nextNotificationNum = String.format("NOTIF-%02d", (num + 1)); 
                }
            }

            notification.setNotificationNum(nextNotificationNum);

            try (PreparedStatement stmtInsert = conn.prepareStatement(insertQuery)) {
                stmtInsert.setString(1, notification.getStudentId());
                stmtInsert.setString(2, notification.getNotificationNum());
                stmtInsert.setString(3, notification.getNotificationMessage().trim());
                stmtInsert.setDate(4, java.sql.Date.valueOf(notification.getNotificationDate())); 

                int rowsAffected = stmtInsert.executeUpdate();
                if (rowsAffected > 0) {
                    JOptionPane.showMessageDialog(parentComponent, "New Notification (" + notification.getNotificationNum() + ") saved successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                }
            }

        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(parentComponent, "Invalid Date Format entered! Please ensure it matches YYYY-MM-DD exactly.", "Format Error", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(parentComponent, "Failed to save new notification:\n" + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
    
    /**
     * Updates an existing notification message in the database using the Notification model object
     */
    public void updateExistingNotification(Notification notification, java.awt.Component parentComponent) {
        if (notification.getNotificationMessage().trim().isEmpty()) {
            JOptionPane.showMessageDialog(parentComponent, "Notification message cannot be empty!", "Validation Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String query = "UPDATE notification SET notification_message = ? WHERE user_id = ? AND notification_num = ?";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, notification.getNotificationMessage().trim());
            stmt.setString(2, notification.getStudentId());
            stmt.setString(3, notification.getNotificationNum()); 

            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected > 0) {
                JOptionPane.showMessageDialog(parentComponent, "Notification " + notification.getNotificationNum() + " updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(parentComponent, "No records were updated.", "Warning", JOptionPane.WARNING_MESSAGE);
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(parentComponent, "Failed to update notification:\n" + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    /**
     * Deletes a specific notification from the database based on User ID and Notification ID
     */
    public void deleteSelectedNotification(String userId, String notificationNum, java.awt.Component parentComponent) {
        int confirm = JOptionPane.showConfirmDialog(parentComponent, 
                "Are you sure you want to permanently delete Notification " + notificationNum + "?", 
                "Confirm Deletion", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);

        if (confirm != JOptionPane.YES_OPTION) {
            return; 
        }

        String query = "DELETE FROM notification WHERE user_id = ? AND notification_num = ?";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, userId);
            stmt.setString(2, notificationNum);

            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected > 0) {
                JOptionPane.showMessageDialog(parentComponent, "Notification " + notificationNum + " deleted successfully!", "Deleted", JOptionPane.INFORMATION_MESSAGE);
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(parentComponent, "Failed to delete notification:\n" + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
    
    // =====================================================================================
    // BORROWING METHODS SECTION
    // =====================================================================================
    
    /**
     * Method to search and display student on Borrowing Frame
     */
    public void searchAndPopulateBorrowingHistory(String inputName, javax.swing.JTable targetTable, javax.swing.JComboBox<String> targetCombo, java.awt.Component parentComponent) {
        javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) targetTable.getModel();
        model.setRowCount(0);
        targetCombo.removeAllItems();

        if (inputName.trim().isEmpty()) {
            JOptionPane.showMessageDialog(parentComponent, "Please type a student name to query history logs!", "Input Missing", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // 🌟 ADJUSTED: Replaced b.book_id with b.isbn
        String historyQuery = "SELECT u.user_id, u.full_name, b.isbn, b.borrow_date, b.due_date " +
                              "FROM users u " +
                              "INNER JOIN borrow_records b ON u.user_id = b.user_id " +
                              "WHERE u.full_name LIKE ? AND u.account_role = 'Student'";
                               
        String notificationQuery = "SELECT n.notification_num FROM notification n " +
                                   "INNER JOIN users u ON n.user_id = u.user_id " +
                                   "WHERE u.full_name LIKE ? AND u.account_role = 'Student'";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD)) {
            
            // 1. Load JTable history grid contents
            try (PreparedStatement stmt = conn.prepareStatement(historyQuery)) {
                stmt.setString(1, "%" + inputName + "%");
                try (ResultSet rs = stmt.executeQuery()) {
                    boolean foundRows = false;
                    while (rs.next()) {
                        String isbn = rs.getString("isbn"); // 🌟 ADJUSTED: Changed parameter targeting column keys
                        String bName = "Library Book Asset (" + isbn + ")"; 
                        String bDate = rs.getString("borrow_date");
                        String rDate = rs.getString("due_date");

                        model.addRow(new Object[]{isbn, bName, bDate, rDate});
                        foundRows = true;
                    }
                    if (!foundRows) {
                        JOptionPane.showMessageDialog(parentComponent, "No matching student borrowing history found.", "No Results", JOptionPane.INFORMATION_MESSAGE);
                    }
                }
            }

            // 2. Load the companion Notification inbox item list dropdown numbers
            try (PreparedStatement stmtNotif = conn.prepareStatement(notificationQuery)) {
                stmtNotif.setString(1, "%" + inputName + "%");
                try (ResultSet rsNotif = stmtNotif.executeQuery()) {
                    boolean foundNotifs = false;
                    while (rsNotif.next()) {
                        targetCombo.addItem(rsNotif.getString("notification_num"));
                        foundNotifs = true;
                    }
                    if (!foundNotifs) {
                        targetCombo.addItem("No Notifications");
                    }
                }
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(parentComponent, "History Load Fail: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
    
    /**
     * Method to display message information
     */
    public String getNotificationMessageText(String notificationNum) {
        String message = "No message content found.";
        String query = "SELECT notification_message FROM notification WHERE notification_num = ?";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, notificationNum);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    message = rs.getString("notification_message");
                }
            }
        } catch (SQLException e) {
            System.err.println("Error fetching notification text: " + e.getMessage());
            message = "Database Error: " + e.getMessage();
        }
        return message;
    }
    
    public void loadFilteredStudentTable(javax.swing.JTable targetTable, String filterName, String filterBook, boolean filterNoReport, boolean filterNoNotification) {
        javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) targetTable.getModel();
        model.setRowCount(0); 

        List<StudentFilter.StudentInfoRow> totalDataRows = new ArrayList<>();
        
        String query = "SELECT u.user_id, b.isbn, u.full_name, b.borrow_date, b.due_date, " +
                       "(SELECT COUNT(*) FROM report r WHERE r.user_id = u.user_id) AS report_count, " +
                       "(SELECT COUNT(*) FROM notification n WHERE n.user_id = u.user_id) AS notif_count " +
                       "FROM borrow_records b " +
                       "INNER JOIN users u ON b.user_id = u.user_id " +
                       "WHERE u.full_name LIKE ? AND (? = 'All Books' OR b.isbn = ?) AND u.account_role = 'Student'";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, "%" + filterName + "%");
            stmt.setString(2, filterBook);
            stmt.setString(3, filterBook);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    String userId = rs.getString("user_id");
                    String isbn = rs.getString("isbn"); 
                    String name = rs.getString("full_name");
                    String borrowDate = rs.getString("borrow_date");
                    String dueDate = rs.getString("due_date");
                    int reportCount = rs.getInt("report_count");
                    int notifCount = rs.getInt("notif_count");

                    totalDataRows.add(new StudentFilter.StudentInfoRow(
                        userId, isbn, name, borrowDate, dueDate, reportCount, notifCount
                    ));
                }
            }

            // Instantiate child filter object via Inheritance relationship dependency
            StudentFilter structuralFilter = new StudentFilter(filterName, filterBook);
            
            // Run the clean condition processing filter logic
            List<StudentFilter.StudentInfoRow> finalDisplayRows = structuralFilter.applyCleanStatusFilter(totalDataRows, filterNoReport, filterNoNotification);

            // Pop elements directly into your table view columns layout rows index grid
            for (StudentFilter.StudentInfoRow row : finalDisplayRows) {
                model.addRow(new Object[]{
                    row.studentId, 
                    row.bookId, 
                    row.studentName, 
                    row.borrowDate, 
                    row.dueDate
                });
            }

        } catch (SQLException e) {
            javax.swing.JOptionPane.showMessageDialog(null, "Filtering process error: " + e.getMessage(), "Database Error", javax.swing.JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
    
    public void populateBookFilterComboBox(javax.swing.JComboBox<String> targetCombo) {
        targetCombo.removeAllItems();
        
        targetCombo.addItem("All Books");

        String query = "SELECT DISTINCT isbn FROM borrow_records ORDER BY isbn ASC";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                String isbn = rs.getString("isbn"); 
                if (isbn != null && !isbn.trim().isEmpty()) {
                    targetCombo.addItem(isbn);
                }
            }

        } catch (SQLException e) {
            System.err.println("Failed to load book filters: " + e.getMessage());
        }
    }
}