package bd.edu.seu.lms.controller;

import bd.edu.seu.lms.model.Book;
import bd.edu.seu.lms.service.BookService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class BookController {
    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }
    @GetMapping("/books")
    public String getBook(Model model){
        List<Book> booksList = bookService.findAllbook();
        model.addAttribute("bookList", booksList);
        model.addAttribute("books", new Book());
        return "book";
    }

    @PostMapping("/add/book")
    public String submitBooks(Book books,Model model) {
        if(books.getNoOfCopy()>0){
            bookService.createbook(books);
            return "redirect:/books";
        }
        else if (books.getNoOfCopy()==0){
            model.addAttribute("error", "The number of copy books cannot be zero.");
            return "redirect:/books";
        }
        else {
            model.addAttribute("error", "The number of copy books cannot be Negative.");
            return "redirect:/books";
        }
    }

    //

    @PostMapping("/updateBook/{id}")
    public String updateBook(@PathVariable String id, @ModelAttribute("book")  Book book, BindingResult result) {
        if (result.hasErrors()) {
            return "book";
        }
        bookService.update(book,id);
        return "redirect:/books";
    }

    @GetMapping("/editBook/{id}")
    public String editBookForm(@PathVariable("id") String id, Model model) {
        Book book = bookService.findbookById(id);
        model.addAttribute("books", book);
        model.addAttribute("bookList",bookService.findAllbook());
        model.addAttribute("showUpdateModal", true);
        return "book";
    }

    @PostMapping("/deleteBook/{id}")
    public String deleteBook(@PathVariable String id) {
        bookService.deletebookById(id);
        return "redirect:/books";
    }

}
