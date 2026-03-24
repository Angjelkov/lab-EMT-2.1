package mk.ukim.finki.wp.laba.model.dto;

import mk.ukim.finki.wp.laba.model.domain.Author;
import mk.ukim.finki.wp.laba.model.domain.Book;
import mk.ukim.finki.wp.laba.model.domain.Country;
import mk.ukim.finki.wp.laba.model.enums.Category;
import mk.ukim.finki.wp.laba.model.enums.State;

public record DisplayBookDto(
        String name,
        Category category,
        DisplayAuthorDto author,
        State state,
        Integer availableCopies
) {
    public static DisplayBookDto createBookDto(Book book) {

        Author bookAuthor = book.getAuthor();
        Country country = book.getAuthor().getCountry();

        DisplayCountryDto displayCountryDto = new DisplayCountryDto(
                country.getName(), country.getContinent()
        );

        DisplayAuthorDto displayAuthorDto = new DisplayAuthorDto(
                bookAuthor.getName(), bookAuthor.getSurname(), displayCountryDto
        );

        return new DisplayBookDto(
                book.getName(),
                book.getCategory(),
                displayAuthorDto,
                book.getState(),
                book.getAvailableCopies()
        );
    }
}
