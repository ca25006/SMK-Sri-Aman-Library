/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package module3;

import java.sql.Connection;
import java.sql.DriverManager;
import javax.swing.JOptionPane;

public class DBConnection { // <--- This is the line that was missing!
    
    // This method creates the bridge between Java and XAMPP
    public static Connection connect() {
        try {
            // The location of your database
            String url = "jdbc:mysql://localhost:3306/smk_sri_aman_library";
            String username = "root"; // XAMPP default username
            String password = "";     // XAMPP default password is blank
            
            // Attempt to connect
            Connection conn = DriverManager.getConnection(url, username, password);
            return conn;
            
        } catch (Exception e) {
            // If it fails, show a red error popup
            JOptionPane.showMessageDialog(null, "Database Connection Failed: " + e.getMessage());
            return null;
        }
    }
} // <--- And this bracket closes the class!
