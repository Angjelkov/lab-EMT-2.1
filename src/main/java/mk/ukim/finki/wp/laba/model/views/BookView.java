package mk.ukim.finki.wp.laba.model.views;

import jakarta.persistence.*;
import lombok.Getter;
import mk.ukim.finki.wp.laba.model.enums.Category;
import mk.ukim.finki.wp.laba.model.enums.State;
import org.hibernate.annotations.Immutable;

@Entity
@Getter
@Immutable
@Table(name = "book_view")
public class BookView {

    @Id
    private Long id;

    private String name;

    @Enumerated(EnumType.STRING)
    private Category category;

    @Enumerated(EnumType.STRING)
    private State state;

    private Integer availableCopies;

    private String authorName;

    private String authorSurname;

    private String countryName;
}
