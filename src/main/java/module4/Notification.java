/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package module4;

/**
 *
 * @author adzim
 */
public class Notification {
    private int notificationId;
    private String studentId;
    private String notificationNum;
    private String notificationMessage;
    private String notificationDate; // 👈 Added tracking field parameter

    // Constructor for creating a new notification entry or passing payloads
    public Notification(String studentId, String notificationNum, String notificationMessage, String notificationDate) {
        this.studentId = studentId;
        this.notificationNum = notificationNum;
        this.notificationMessage = notificationMessage;
        this.notificationDate = notificationDate;
    }

    // Getters and Setters
    public int getNotificationId() { return notificationId; }
    public void setNotificationId(int notificationId) { this.notificationId = notificationId; }

    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }

    public String getNotificationNum() { return notificationNum; }
    public void setNotificationNum(String notificationNum) { this.notificationNum = notificationNum; }

    public String getNotificationMessage() { return notificationMessage; }
    public void setNotificationMessage(String notificationMessage) { this.notificationMessage = notificationMessage; }

    public String getNotificationDate() { return notificationDate; }
    public void setNotificationDate(String notificationDate) { this.notificationDate = notificationDate; }
}