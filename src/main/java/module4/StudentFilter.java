/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package module4;

import java.util.ArrayList;
import java.util.List;

/**
 * Demonstrates INHERITANCE (StudentFilter IS-A LibraryFilter)
 */
public class StudentFilter extends LibraryFilter {
    private String selectedBookId;

    public StudentFilter(String studentNameKeyword, String selectedBookId) {
        super(studentNameKeyword);
        this.selectedBookId = selectedBookId;
    }

    /**
     * Data structure used to temporarily hold clean student borrowing info.
     * Demonstrates AGGREGATION when inside a List.
     */
    public static class StudentInfoRow {
        String studentId;
        String bookId;
        String studentName;
        String borrowDate;
        String dueDate;
        int reportCount;
        int notificationCount;

        public StudentInfoRow(String studentId, String bookId, String studentName, String borrowDate, String dueDate, int reportCount, int notificationCount) {
            this.studentId = studentId;
            this.bookId = bookId;
            this.studentName = studentName;
            this.borrowDate = borrowDate;
            this.dueDate = dueDate;
            this.reportCount = reportCount;
            this.notificationCount = notificationCount;
        }
    }

    /**
     * Filters student data based on checkbox flags.
     * If checkNoReport is true, it keeps only students with 0 reports.
     * If checkNoNotification is true, it keeps only students with 0 notifications.
     */
    public List<StudentInfoRow> applyCleanStatusFilter(List<StudentInfoRow> rawData, boolean filterNoReport, boolean filterNoNotification) {
        List<StudentInfoRow> filteredResult = new ArrayList<>();

        for (StudentInfoRow row : rawData) {
            boolean matchesReportCriteria = true;
            boolean matchesNotificationCriteria = true;

            // If librarian checked "Report", look for students with NO reports (count == 0)
            if (filterNoReport && row.reportCount > 0) {
                matchesReportCriteria = false;
            }

            // If librarian checked "Notification", look for students with NO notifications (count == 0)
            if (filterNoNotification && row.notificationCount > 0) {
                matchesNotificationCriteria = false;
            }

            // Add the row only if it successfully clears both checked criteria conditions
            if (matchesReportCriteria && matchesNotificationCriteria) {
                filteredResult.add(row);
            }
        }

        return filteredResult;
    }
}