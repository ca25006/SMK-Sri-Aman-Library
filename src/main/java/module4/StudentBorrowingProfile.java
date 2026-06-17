/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package module4;

import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author adzim
 */
public class StudentBorrowingProfile {
    private String studentId;
    private String studentName;
    // Aggregation: The profile contains a collection of record references
    private List<BorrowRecordDetails> historyLogs;

    public StudentBorrowingProfile(String studentId, String studentName) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.historyLogs = new ArrayList<>();
    }

    public void addLog(BorrowRecordDetails record) {
        this.historyLogs.add(record);
    }

    public List<BorrowRecordDetails> getHistoryLogs() { return historyLogs; }
    public String getStudentId() { return studentId; }
    public String getStudentName() { return studentName; }
}

class BorrowRecordDetails {
    private String bookId;
    private String bookName;
    private String borrowDate;
    private String returnDate;

    public BorrowRecordDetails(String bookId, String bookName, String borrowDate, String returnDate) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.borrowDate = borrowDate;
        this.returnDate = returnDate;
    }

    public String getBookId() { return bookId; }
    public String getBookName() { return bookName; }
    public String getBorrowDate() { return borrowDate; }
    public String getReturnDate() { return returnDate; }
}
