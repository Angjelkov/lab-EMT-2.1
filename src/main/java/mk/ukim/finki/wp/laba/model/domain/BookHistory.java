package mk.ukim.finki.wp.laba.model.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Entity
public class BookHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Setter
    private Long bookId;

    @Setter
    @ElementCollection
    private List<String> description;

    public BookHistory() {}

}