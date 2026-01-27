package bd.edu.seu.lms.service;

import bd.edu.seu.lms.model.BookReport;
import bd.edu.seu.lms.repository.BookReportRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookReportService {
    private final BookReportRepository bookReportRepository;

    public BookReportService(BookReportRepository bookReportRepository) {
        this.bookReportRepository = bookReportRepository;
    }

    public BookReport createBookReport(BookReport bookReport){
        return bookReportRepository.save(bookReport);
    }
    public List<BookReport> findAllBookReport(){
        return bookReportRepository.findAll();
    }
    public BookReport findBookReportById(String id){
        return bookReportRepository.findById(id).orElse(null);
    }
    public void deleteBookReportById(String id){
        bookReportRepository.deleteById(id);
    }
    public void update(BookReport updatedBookReport,String id){
        BookReport bookReport = bookReportRepository.findById(id).orElse(null);
        if(bookReport!=null){

            
            bookReportRepository.save(bookReport);
        }
    }
}
