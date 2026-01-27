package bd.edu.seu.lms.model;

import bd.edu.seu.lms.audit.AuditableDocument;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class IssueBook extends AuditableDocument {
    @Id
    private String id;
   @DBRef
    private Book books = new Book();;
    @DBRef
    private Member members =new Member();
    private LocalDate issueDate;
    private LocalDate dueDate;

    public IssueBook() {
    }

    public IssueBook(String id, Book books, Member members, LocalDate issueDate, LocalDate dueDate) {
        this.id = id;
        this.books = books;
        this.members = members;
        this.issueDate = issueDate;
        this.dueDate = dueDate;
    }
    public void setMembers(Member members) {
        this.members = members;
    }

    public String getId() {
        return id;
    }

    public Book getBooks() {
        return books;
    }

    public void setBooks(Book books) {
        this.books = books;
    }

    public Member getMembers() {
        return members;
    }
    public LocalDate getIssueDate() {
        return issueDate;
    }

    public void setIssueDate(LocalDate issueDate) {
        this.issueDate = issueDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }


    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

}
