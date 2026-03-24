package mk.ukim.finki.wp.laba.service.application.impl;

import lombok.RequiredArgsConstructor;
import mk.ukim.finki.wp.laba.model.domain.Author;
import mk.ukim.finki.wp.laba.model.domain.Book;
import mk.ukim.finki.wp.laba.model.dto.CreateBookDto;
import mk.ukim.finki.wp.laba.model.dto.DisplayBookDto;
import mk.ukim.finki.wp.laba.model.enums.Category;
import mk.ukim.finki.wp.laba.model.enums.State;
import mk.ukim.finki.wp.laba.model.projections.BookComplexProjection;
import mk.ukim.finki.wp.laba.model.views.BookPreviewView;
import mk.ukim.finki.wp.laba.model.views.BookView;
import mk.ukim.finki.wp.laba.service.application.BookApplicationService;
import mk.ukim.finki.wp.laba.service.application.BookHistoryApplicationService;
import mk.ukim.finki.wp.laba.service.domain.AuthorService;
import mk.ukim.finki.wp.laba.service.domain.BookService;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookApplicationServiceImpl implements BookApplicationService {

    private final BookService bookService;
    private final AuthorService authorService;
    private final BookHistoryApplicationService bookHistoryService;

    @Override
    public DisplayBookDto addBook(CreateBookDto createBookDto) {
        Author author = authorService.getAuthorById(createBookDto.authorId());
        Book book = createBookDto.createBook(author);
        Book newBook = bookService.addBook(book);

        bookHistoryService.logAction(newBook.getId(), "ADDED");

        return DisplayBookDto.createBookDto(newBook);
    }

    @Override
    public DisplayBookDto editBook(Long id, CreateBookDto createBookDto) {
        Author author = authorService.getAuthorById(createBookDto.authorId());
        Book book = createBookDto.createBook(author);
        Book newBook = bookService.editBook(id, book);

        bookHistoryService.logAction(id, "UPDATED");

        return DisplayBookDto.createBookDto(newBook);
    }

    @Override
    public DisplayBookDto deleteBook(Long id) {
        Book book = bookService.deleteBook(id);

        bookHistoryService.logAction(id, "DELETED");

        return DisplayBookDto.createBookDto(book);
    }

    @Override
    public DisplayBookDto makeBookUnavailable(Long id) {
        Book book = bookService.makeBookUnavailable(id);

        bookHistoryService.logAction(id, "RENTED");

        return DisplayBookDto.createBookDto(book);
    }

    @Override
    public BookComplexProjection getBookComplexProjectionById(Long id) {
        return bookService.getBookComplexProjectionById(id);
    }

    @Override
    public BookView getBookViewById(Long id) {
        return bookService.getBookViewById(id);
    }

    @Override
    public List<BookPreviewView> getBookPreviewView() {
        return bookService.getBookPreviewView();
    }

    @Override
    public DisplayBookDto findWithAuthorById(Long id) {
        Book book = bookService.findWithAuthorById(id);
        return DisplayBookDto.createBookDto(book);
    }

    @Override
    public Page<DisplayBookDto> getBooksWithPagination(Category category, State state, Long authorId, Boolean available, int page, int size, String sortBy) {
        return bookService.getBooksWithPagination(category, state, authorId, available, page, size, sortBy)
                .map(DisplayBookDto::createBookDto);
    }
}
