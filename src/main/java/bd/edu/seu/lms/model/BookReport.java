package bd.edu.seu.lms.model;

import org.springframework.data.annotation.Id;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class BookReport extends IssueBook{

    public BookReport(String id, Book books, Member members, LocalDate issueDate, LocalDate dueDate, LocalDate returnDate) {
        super(id, books, members, issueDate, dueDate);
        this.returnDate = returnDate;
    }
    public BookReport(String id, Book books, Member members, LocalDate issueDate, LocalDate dueDate, LocalDate returnDate, double fine) {
        super(id, books, members, issueDate, dueDate);
        this.returnDate = returnDate;
        this.fine = fine;
    }
    public BookReport() {
    }

    private LocalDate returnDate;
    private double fine;
    public void calculateFine() {
        if (returnDate != null && returnDate.isAfter(getDueDate())) {
            long daysLate = ChronoUnit.DAYS.between(getDueDate(), returnDate);
            this.fine = daysLate * 50;
        } else {
            this.fine = 0;
        }
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    public void setFine(double fine) {
        this.fine = fine;
    }

    public double getFine() {
        return fine;
    }
    public void populateFromIssueBook(IssueBook issueBook) {
        setBooks(issueBook.getBooks());
        setMembers(issueBook.getMembers());
        setIssueDate(issueBook.getIssueDate());
        setDueDate(issueBook.getDueDate());
        setReturnDate(LocalDate.now());
        calculateFine();
    }
}
