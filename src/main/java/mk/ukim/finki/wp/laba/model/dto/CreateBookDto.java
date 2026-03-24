package mk.ukim.finki.wp.laba.model.dto;

import mk.ukim.finki.wp.laba.model.domain.Author;
import mk.ukim.finki.wp.laba.model.domain.Book;
import mk.ukim.finki.wp.laba.model.enums.Category;
import mk.ukim.finki.wp.laba.model.enums.State;

public record CreateBookDto(
        String name,
        Category category,
        Long authorId,
        State state,
        Integer availableCopies
) {

    public Book createBook(Author author) {
        return new Book(name, category, author, state, availableCopies);
    }
}
