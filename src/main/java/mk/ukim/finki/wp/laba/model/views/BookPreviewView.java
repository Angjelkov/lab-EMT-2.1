package mk.ukim.finki.wp.laba.model.views;

import jakarta.persistence.*;
import lombok.Getter;
import mk.ukim.finki.wp.laba.model.enums.Category;
import org.hibernate.annotations.Immutable;

@Entity
@Getter
@Immutable
@Table(name = "book_preview_view")
public class BookPreviewView {

    @Id
    @Enumerated(EnumType.STRING)
    Category category;

    Integer numberOfBooks;

    Integer numberOfAvailableCopies;
}
