package bd.edu.seu.lms.repository;

import bd.edu.seu.lms.model.IssueBook;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IssueBookRepository extends MongoRepository<IssueBook,String> {
}
