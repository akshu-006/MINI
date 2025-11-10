package Module1;

import java.time.LocalDate;

public class Transaction {
    private String bookId;
    private String memberId;
    private LocalDate issueDate;
    private LocalDate returnDate;

    public Transaction(String bookId, String memberId, LocalDate issueDate, LocalDate returnDate) {
        this.bookId = bookId;
        this.memberId = memberId;
        this.issueDate = issueDate;
        this.returnDate = returnDate;
    }

    // ✅ These getters are required in Library.java
    public String getBookId() {
        return bookId;
    }

    public String getMemberId() {
        return memberId;
    }

    public LocalDate getIssueDate() {
        return issueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    @Override
    public String toString() {
        return "Transaction [Book ID=" + bookId + ", Member ID=" + memberId +
                ", Issue Date=" + issueDate + ", Return Date=" + returnDate + "]";
    }
}

