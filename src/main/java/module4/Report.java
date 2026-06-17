/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package module4;

/**
 *
 * @author adzim
 */
public class Report {
    private int reportId; // The auto-increment int key
    private String reportNum; // The Alphanumeric code (e.g., REP101)
    private String studentId;
    private String reportMessage;
    private String reportDate; // 👈 Added Date tracking variable

    // Constructor for creating a new report
    public Report(String studentId, String reportNum, String reportMessage, String reportDate) {
        this.studentId = studentId;
        this.reportNum = reportNum;
        this.reportMessage = reportMessage;
        this.reportDate = reportDate;
    }

    // Getters and Setters
    public int getReportId() { return reportId; }
    public void setReportId(int reportId) { this.reportId = reportId; }

    public String getReportNum() { return reportNum; }
    public void setReportNum(String reportNum) { this.reportNum = reportNum; }

    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }

    public String getReportMessage() { return reportMessage; }
    public void setReportMessage(String reportMessage) { this.reportMessage = reportMessage; }

    public String getReportDate() { return reportDate; }
    public void setReportDate(String reportDate) { this.reportDate = reportDate; }
}