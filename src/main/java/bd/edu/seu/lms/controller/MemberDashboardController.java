package bd.edu.seu.lms.controller;

import bd.edu.seu.lms.model.*;
import bd.edu.seu.lms.service.BookReportService;
import bd.edu.seu.lms.service.BookService;
import bd.edu.seu.lms.service.IssueBookService;
import bd.edu.seu.lms.service.MemberService;
import jakarta.servlet.http.HttpSession;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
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
public class MemberDashboardController {
    private final BookService bookService;
    private final MemberService memberService;
    private final IssueBookService issueBookService;
    private final BookReportService bookReportService;

    public MemberDashboardController(BookService bookService, MemberService memberService, IssueBookService issueBookService, BookReportService bookReportService) {
        this.bookService = bookService;
        this.memberService = memberService;
        this.issueBookService = issueBookService;
        this.bookReportService = bookReportService;
    }

    @GetMapping("/memberDashboard")
    public String showMemberDashboard(HttpSession session, Model model) {

        String successMessage = (String) session.getAttribute("successMessage");
        if (successMessage != null) {
            model.addAttribute("successMessage", successMessage);
            session.removeAttribute("successMessage");
        }

        List<BookReport> bookReports = bookReportService.findAllBookReport(); // get all returned books

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User loggedUser = (User) authentication.getPrincipal();


        List<BookReport> memberBookReports = bookReports.stream()
                .filter(report -> report.getMembers() != null
                        &&loggedUser.getEmail().contains(report.getMembers().getEmail()))
                .collect(Collectors.toList());

        List<String> last7DaysLabels = new ArrayList<>();
        List<Double> last7DaysFine = new ArrayList<>();
        LocalDate today = LocalDate.now();

        for (int i = 6; i >= 0; i--) {
            LocalDate date = today.minusDays(i);
            last7DaysLabels.add(date.getMonth().name().substring(0, 3) + " " + date.getDayOfMonth());

            double fineForDate = memberBookReports.stream()
                    .filter(report -> report.getReturnDate() != null && report.getReturnDate().equals(date))
                    .mapToDouble(BookReport::getFine)
                    .sum();
            System.out.println(fineForDate);
            last7DaysFine.add(fineForDate);
        }

        model.addAttribute("last7DaysLabelsString", String.join(",", last7DaysLabels));
        model.addAttribute("last7DaysFineString", last7DaysFine.stream()
                .map(String::valueOf)
                .collect(Collectors.joining(",")));

        model.addAttribute("books", bookService.findAllbook());

        LocalDate dueSoonDate = today.plusDays(3);


        List<IssueBook> issueBookList = issueBookService.findAllIssueBook();
        List<IssueBook> upcomingDueBooks = issueBookList.stream()
                .filter(issueBook -> issueBook.getMembers().getEmail().equals(loggedUser.getEmail()))
                .filter(issueBook ->
                        issueBook.getDueDate().isEqual(today) ||
                                issueBook.getDueDate().isBefore(dueSoonDate))
                .collect(Collectors.toList());

        List<IssueBook> overdueBooks = issueBookList.stream()
                .filter(issueBook -> issueBook.getMembers().getEmail().equals(loggedUser.getEmail()))
                .filter(issueBook -> issueBook.getDueDate().isBefore(today))
                .collect(Collectors.toList());

        model.addAttribute("upcomingDueBooks", upcomingDueBooks);
        model.addAttribute("overdueBooks", overdueBooks);

        return "member_dashboard";
    }

    @GetMapping("/member-last7days-fine/book/{bookId}")
    @ResponseBody
    public Map<String, Object> getLast7DaysFineByBookIdForMember(@PathVariable String bookId) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();


        LocalDate today = LocalDate.now();
        List<String> labels = new ArrayList<>();
        List<Double> fineList = new ArrayList<>();

        User loggedUser = (User) authentication.getPrincipal();

        List<BookReport> reports = bookReportService.findAllBookReport().stream()
                .filter(report -> report.getBooks() != null
                        && report.getBooks().getId().equals(bookId)
                        && report.getMembers() != null
                        && loggedUser.getEmail().contains(report.getMembers().getEmail()))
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
