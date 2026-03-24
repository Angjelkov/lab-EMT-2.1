package mk.ukim.finki.wp.laba.repository;

import mk.ukim.finki.wp.laba.model.domain.BookHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookHistoryRepository extends JpaRepository<BookHistory, Long> {
}
