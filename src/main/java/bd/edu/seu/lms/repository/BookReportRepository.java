package bd.edu.seu.lms.repository;

import bd.edu.seu.lms.model.BookReport;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookReportRepository extends MongoRepository<BookReport,String> {
}
