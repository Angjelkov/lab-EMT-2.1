package mk.ukim.finki.wp.laba.model.specifications;

import jakarta.persistence.criteria.Predicate;
import mk.ukim.finki.wp.laba.model.domain.Book;
import mk.ukim.finki.wp.laba.model.enums.Category;
import mk.ukim.finki.wp.laba.model.enums.State;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

public class BookSpecification {

    public static Specification<Book> filterBooks(
            Category category,
            State state,
            Long authorId,
            Boolean available
    ) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (category != null) {
                predicates.add(cb.equal(root.get("category"), category));
            }

            if (state != null) {
                predicates.add(cb.equal(root.get("state"), state));
            }

            if (authorId != null) {
                predicates.add(cb.equal(root.get("author").get("id"), authorId));
            }

            if (available != null) {
                if (available) {
                    predicates.add(cb.greaterThan(root.get("availableCopies"), 0));
                } else {
                    predicates.add(cb.equal(root.get("availableCopies"), 0));
                }
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}