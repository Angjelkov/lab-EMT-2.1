package mk.ukim.finki.wp.laba.service.application;

import mk.ukim.finki.wp.laba.model.dto.CreateBookDto;
import mk.ukim.finki.wp.laba.model.dto.DisplayBookDto;
import mk.ukim.finki.wp.laba.model.enums.Category;
import mk.ukim.finki.wp.laba.model.enums.State;
import mk.ukim.finki.wp.laba.model.projections.BookComplexProjection;
import mk.ukim.finki.wp.laba.model.views.BookPreviewView;
import mk.ukim.finki.wp.laba.model.views.BookView;
import org.springframework.data.domain.Page;

import java.util.List;

public interface BookApplicationService {
    DisplayBookDto addBook(CreateBookDto createBookDto);
    DisplayBookDto editBook(Long id, CreateBookDto createBookDto);
    DisplayBookDto deleteBook(Long id);
    DisplayBookDto makeBookUnavailable(Long id);
    BookComplexProjection getBookComplexProjectionById(Long id);
    BookView getBookViewById(Long id);
    List<BookPreviewView> getBookPreviewView();
    DisplayBookDto findWithAuthorById(Long id);
    Page<DisplayBookDto> getBooksWithPagination(Category category, State state, Long authorId, Boolean available, int page, int size, String sortBy);
}
