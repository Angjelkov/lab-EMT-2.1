package mk.ukim.finki.wp.laba.repository;

import mk.ukim.finki.wp.laba.model.domain.Book;
import mk.ukim.finki.wp.laba.model.projections.BookComplexProjection;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BookRepository extends JpaRepository<Book, Long>, JpaSpecificationExecutor<Book> {
    @Query(value = "select b.id, b.name, b.category, b.state, b.available_copies, a.name as author_name, a.surname as author_surname, c.name as country_name\n" +
            "from books b join authors a on b.author_id = a.id\n" +
            "join countries c on a.country_id = c.id\n" +
            "where b.id = :id;", nativeQuery = true)
    BookComplexProjection getBookComplexProjectionById(@Param("id") Long id);

    @EntityGraph(value = "shopping-cart-entity-graph", type = EntityGraph.EntityGraphType.FETCH)
    Optional<Book> findWithAuthorById(Long id);
}
