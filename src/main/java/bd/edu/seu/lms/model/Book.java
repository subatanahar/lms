package bd.edu.seu.lms.model;

import bd.edu.seu.lms.audit.AuditableDocument;
import org.springframework.data.annotation.Id;

public class Book extends AuditableDocument {
    @Id
    private String id;
    private String title;

    private String authors;
    private String isbn;
    private int noOfCopy;

    public Book() {
    }

    public Book(String id, String title, String authors, String isbn, int noOfCopy) {
        this.id = id;
        this.title = title;
        this.authors = authors;
        this.isbn = isbn;
        this.noOfCopy = noOfCopy;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthors() {
        return authors;
    }
    public void setAuthors(String authors) {
        this.authors = authors;
    }
    public String getIsbn() {
        return isbn;
    }
    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }
    public int getNoOfCopy() {
        return noOfCopy;
    }
    public void setNoOfCopy(int noOfCopy) {
        this.noOfCopy = noOfCopy;
    }
}
