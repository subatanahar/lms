package bd.edu.seu.lms.service;

import bd.edu.seu.lms.model.Book;
import bd.edu.seu.lms.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {
    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }
    public Book createbook(Book book){
        return bookRepository.save(book);
    }
    public List<Book> findAllbook(){
        return bookRepository.findAll();
    }
    public Book findbookById(String id){
        return bookRepository.findById(id).orElse(null);
    }
    public void deletebookById(String id){
        bookRepository.deleteById(id);
    }
    public void update(Book updatedBook,String id){
        Book book = bookRepository.findById(id).orElse(null);
        if(book!=null){

          
            book.setAuthors(updatedBook.getAuthors());
            book.setIsbn(updatedBook.getIsbn());
            book.setTitle(updatedBook.getTitle());
            book.setNoOfCopy(updatedBook.getNoOfCopy());

            bookRepository.save(book);
        }
    }
}
