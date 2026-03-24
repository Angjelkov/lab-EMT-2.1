package mk.ukim.finki.wp.laba.repository;

import mk.ukim.finki.wp.laba.model.domain.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AuthorRepository extends JpaRepository<Author, Long> {
}
