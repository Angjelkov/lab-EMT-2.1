package mk.ukim.finki.wp.laba.service.domain;

import mk.ukim.finki.wp.laba.model.domain.Book;
import mk.ukim.finki.wp.laba.model.enums.Category;
import mk.ukim.finki.wp.laba.model.enums.State;
import mk.ukim.finki.wp.laba.model.projections.BookComplexProjection;
import mk.ukim.finki.wp.laba.model.views.BookPreviewView;
import mk.ukim.finki.wp.laba.model.views.BookView;
import org.springframework.data.domain.Page;

import java.util.List;

public interface BookService {
    Book findById(Long id);
    Book addBook(Book book);
    Book editBook(Long id, Book book);
    Book deleteBook(Long id);
    Book makeBookUnavailable(Long id);
    BookComplexProjection  getBookComplexProjectionById(Long id);
    BookView getBookViewById(Long id);
    List<BookPreviewView> getBookPreviewView();
    Book findWithAuthorById(Long id);
    Page<Book> getBooksWithPagination(Category category, State state, Long authorId, Boolean available, int page, int size, String sortBy);
}
