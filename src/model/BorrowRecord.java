package model;

import java.time.LocalDate;

public class BorrowRecord {

    private int bookId;
    private int memberId;
    private LocalDate issueDate;
    private LocalDate dueDate;

    // 🔥 REQUIRED constructor
    public BorrowRecord(int bookId, int memberId) {
        this.bookId = bookId;
        this.memberId = memberId;
        this.issueDate = LocalDate.now();
        this.dueDate = LocalDate.now().plusDays(14); // 14-day policy
    }

    public int getBookId() {
        return bookId;
    }

    public int getMemberId() {
        return memberId;
    }

    public LocalDate getIssueDate() {
        return issueDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }
}
