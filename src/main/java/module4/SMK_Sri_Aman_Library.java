/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package module4;

/**
 *
 * @author adzim
 */
public class SMK_Sri_Aman_Library {

    public static void main(String[] args) {
        
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                // 1. Create an instance of your visual frame dashboard window
                NotificationAndReportingFrame mainDashboard = new NotificationAndReportingFrame();
                
                // 2. Make the dashboard appear visually on the screen
                mainDashboard.setVisible(true);
            }
        });
    }
}

