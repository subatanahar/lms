package bd.edu.seu.lms.controller;

import bd.edu.seu.lms.model.Book;
import bd.edu.seu.lms.model.BookReport;
import bd.edu.seu.lms.model.IssueBook;
import bd.edu.seu.lms.model.Member;
import bd.edu.seu.lms.service.BookReportService;
import bd.edu.seu.lms.service.BookService;
import bd.edu.seu.lms.service.IssueBookService;
import bd.edu.seu.lms.service.MemberService;
import com.fasterxml.jackson.core.JsonProcessingException;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ResponseBody;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Controller
public class DashboardController {

    private final BookService bookService;
    private final MemberService memberService;
    private final IssueBookService issueBookService;
    private final BookReportService bookReportService;

    public DashboardController(BookService bookService, MemberService memberService, IssueBookService issueBookService, BookReportService bookReportService) {
        this.bookService = bookService;
        this.memberService = memberService;
        this.issueBookService = issueBookService;
        this.bookReportService = bookReportService;
    }

    @GetMapping("/dashboard")
    public String showDashboard(HttpSession session, Model model) throws JsonProcessingException {


        String successMessage = (String) session.getAttribute("successMessage");
        if (successMessage != null) {
            model.addAttribute("successMessage", successMessage);
            session.removeAttribute("successMessage");
        }

        List<Book> booksList = bookService.findAllbook();
        long totalBook = booksList.stream().count();
        model.addAttribute("totalBook", totalBook);

        List<Member> membersList = memberService.findAllMember();
        long totalMember = membersList.stream().count();
        model.addAttribute("totalMember", totalMember);

        LocalDate today = LocalDate.now();
        List<IssueBook> issueBookList = issueBookService.findAllIssueBook();
        long todayIssuedBook = issueBookList.stream().filter(issueBook -> issueBook.getIssueDate().isEqual(today)).count();
        model.addAttribute("todayIssuedBook", todayIssuedBook);


        List<BookReport> bookReports = bookReportService.findAllBookReport(); // get all returned books

        List<String> last7DaysLabels = new ArrayList<>();
        List<Double> last7DaysFine = new ArrayList<>();

        for (int i = 6; i >= 0; i--) {
            LocalDate date = today.minusDays(i);
            last7DaysLabels.add(date.getMonth().name().substring(0, 3) + " " + date.getDayOfMonth());

            double fineForDate = bookReports.stream()
                    .filter(report -> report.getReturnDate() != null && report.getReturnDate().equals(date))
                    .mapToDouble(BookReport::getFine)
                    .sum();

            last7DaysFine.add(fineForDate);
        }

        model.addAttribute("last7DaysLabelsString", String.join(",", last7DaysLabels));
        model.addAttribute("last7DaysFineString", last7DaysFine.stream()
                .map(String::valueOf)
                .collect(Collectors.joining(",")));

        model.addAttribute("books",bookService.findAllbook());
        return "dashboard";
    }

    // last 7 day bar chart filtered by book ID
    @GetMapping("/library-last7days-fine/book/{bookId}")
    @ResponseBody
    public Map<String, Object> getLast7DaysFineByBookId(@PathVariable String bookId) {
        LocalDate today = LocalDate.now();

        List<String> labels = new ArrayList<>();
        List<Double> fineList = new ArrayList<>();

        List<BookReport> reports = bookReportService.findAllBookReport().stream()
                .filter(report -> report.getBooks() != null
                        && report.getBooks().getId().equals(bookId))
                .collect(Collectors.toList());

        for (int i = 6; i >= 0; i--) {
            LocalDate date = today.minusDays(i);
            labels.add(date.getMonth().name().substring(0, 3) + " " + date.getDayOfMonth());

            double fineForDate = reports.stream()
                    .filter(report -> report.getReturnDate() != null && report.getReturnDate().equals(date))
                    .mapToDouble(BookReport::getFine)
                    .sum();

            fineList.add(fineForDate);
        }

        Map<String, Object> data = new HashMap<>();
        data.put("labels", labels);
        data.put("fine", fineList);

        return data;
    }


}
