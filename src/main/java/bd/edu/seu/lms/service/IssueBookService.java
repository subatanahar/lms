package bd.edu.seu.lms.service;

import bd.edu.seu.lms.model.IssueBook;
import bd.edu.seu.lms.repository.IssueBookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class IssueBookService {
    private final IssueBookRepository issueBookRepository;

    public IssueBookService(IssueBookRepository issueBookRepository) {
        this.issueBookRepository = issueBookRepository;
    }

    public IssueBook createIssueBook(IssueBook IssueBook){
        return issueBookRepository.save(IssueBook);
    }
    public List<IssueBook> findAllIssueBook(){
        return issueBookRepository.findAll();
    }


    public IssueBook findIssueBookById(String id){
        return issueBookRepository.findById(id).orElse(null);
    }
    public void deleteIssueBookById(String id){
        issueBookRepository.deleteById(id);
    }
    public void update(IssueBook updatedIssueBook,String id){
        IssueBook issueBook = issueBookRepository.findById(id).orElse(null);
        if(issueBook!=null){

        }
    }
}
