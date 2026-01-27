package bd.edu.seu.lms.controller;

import bd.edu.seu.lms.model.Book;
import bd.edu.seu.lms.model.BookReport;
import bd.edu.seu.lms.model.IssueBook;
import bd.edu.seu.lms.model.Member;
import bd.edu.seu.lms.service.BookReportService;
import bd.edu.seu.lms.service.BookService;
import bd.edu.seu.lms.service.IssueBookService;
import bd.edu.seu.lms.service.MemberService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@Controller
public class IssueBookController {
    private final IssueBookService issueBookService;
    private final BookService bookService;
    private final MemberService memberService;
    private final BookReportService bookReportService;

    public IssueBookController(IssueBookService issueBookService, BookService bookService, MemberService memberService, BookReportService bookReportService) {
        this.issueBookService = issueBookService;
        this.bookService = bookService;
        this.memberService = memberService;
        this.bookReportService = bookReportService;
    }

    @GetMapping("/issueBook")
    public String showIssueBookPage(Model model) {
        model.addAttribute("issueBook", new IssueBook());
        model.addAttribute("books", bookService.findAllbook());
        model.addAttribute("members", memberService.findAllMember());
        model.addAttribute("issuedBooks", issueBookService.findAllIssueBook());
        return "issue_book";
    }

    @PostMapping("/issueBook")
    public String issueBook(@ModelAttribute IssueBook issueBook, @RequestParam("bookId") String bookId,
                            @RequestParam("memberId") String memberId) {
        Book book = bookService.findbookById(bookId);
        Member member = memberService.findMemberById(memberId);
        issueBook.setBooks(book);
        issueBook.setMembers(member);
        issueBook.setIssueDate(LocalDate.now());
        issueBookService.createIssueBook(issueBook);
        book.setNoOfCopy(book.getNoOfCopy() - 1);

        bookService.createbook(book);
        return "redirect:/issueBook";
    }

    @PostMapping("/return_book/return/{id}")
    public String returnBook(@PathVariable String id) {
        IssueBook issueBook = issueBookService.findIssueBookById(id);
        BookReport report = new BookReport();

        if (issueBook != null) {
            report.populateFromIssueBook(issueBook);

            Book book = issueBook.getBooks();
            book.setNoOfCopy(book.getNoOfCopy() + 1);
            bookService.createbook(book);
        }
        bookReportService.createBookReport(report);
        issueBookService.deleteIssueBookById(issueBook.getId());
        return "redirect:/issueBook";
    }
}
