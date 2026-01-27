package bd.edu.seu.lms.controller;

import bd.edu.seu.lms.model.BookReport;
import bd.edu.seu.lms.model.IssueBook;
import bd.edu.seu.lms.service.BookReportService;
import bd.edu.seu.lms.service.BookService;
import bd.edu.seu.lms.service.MemberService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class BookReportController {
    private final BookReportService bookReportService;
    private final MemberService memberService;
    private final BookService bookService;

    public BookReportController(BookReportService bookReportService, MemberService memberService, BookService bookService) {
        this.bookReportService = bookReportService;
        this.memberService = memberService;
        this.bookService = bookService;
    }

    @GetMapping("/reports")
    public String showBookReportPage(Model model) {
        model.addAttribute("reports", bookReportService.findAllBookReport());
        model.addAttribute("books",bookService.findAllbook());
        model.addAttribute("members",memberService.findAllMember());
       return "book_report";
    }

    @PostMapping("/deleteReport/{id}")
    public String deleteReport(@PathVariable String id) {
        bookReportService.deleteBookReportById(id);
        return "redirect:/reports";
    }
}
