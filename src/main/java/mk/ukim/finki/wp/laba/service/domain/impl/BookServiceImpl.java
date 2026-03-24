package mk.ukim.finki.wp.laba.service.domain.impl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import mk.ukim.finki.wp.laba.events.NotAvailableBookEvent;
import mk.ukim.finki.wp.laba.model.domain.Book;
import mk.ukim.finki.wp.laba.model.enums.Category;
import mk.ukim.finki.wp.laba.model.enums.State;
import mk.ukim.finki.wp.laba.model.exception.BookNotFoundException;
import mk.ukim.finki.wp.laba.model.exception.InvalidOperationBookException;
import mk.ukim.finki.wp.laba.model.projections.BookComplexProjection;
import mk.ukim.finki.wp.laba.model.specifications.BookSpecification;
import mk.ukim.finki.wp.laba.model.views.BookPreviewView;
import mk.ukim.finki.wp.laba.model.views.BookView;
import mk.ukim.finki.wp.laba.repository.BookPreviewViewRepository;
import mk.ukim.finki.wp.laba.repository.BookRepository;
import mk.ukim.finki.wp.laba.repository.BookViewRepository;
import mk.ukim.finki.wp.laba.service.domain.BookService;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;
    private final BookViewRepository bookViewRepository;
    private final BookPreviewViewRepository bookPreviewViewRepository;
    private final ApplicationEventPublisher applicationEventPublisher;

    @Override
    public Book findById(Long id) {
        Optional<Book> optionalBook = bookRepository.findById(id);

        if (optionalBook.isPresent()) {
            return optionalBook.get();
        } else {
            throw new BookNotFoundException("Book not found");
        }
    }

    @Override
    public Book addBook(Book book) {
        return bookRepository.save(book);
    }

    @Override
    public Book editBook(Long id, Book book) {
        Book databaseBook = findById(id);

        if (book.getName() != null) {
            databaseBook.setName(book.getName());
        }

        if (book.getCategory() != null) {
            databaseBook.setCategory(book.getCategory());
        }

        if (book.getAuthor() != null) {
            databaseBook.setAuthor(book.getAuthor());
        }

        if (book.getState() != null) {
            databaseBook.setState(book.getState());
        }

        if (book.getAvailableCopies() != null) {
            databaseBook.setAvailableCopies(book.getAvailableCopies());
        }

        return bookRepository.save(databaseBook);
    }

    @Override
    public Book deleteBook(Long id) {
        Book book = findById(id);

        if (book.getState().equals(State.BAD)) {
            bookRepository.delete(book);
            return book;
        } else {
            throw new InvalidOperationBookException("Book State not BAD");
        }
    }

    @Override
    @Transactional
    public Book makeBookUnavailable(Long id) {
        Book book = findById(id);
        book.setAvailableCopies(0);
        Book savedBook = bookRepository.save(book);
        applicationEventPublisher.publishEvent(new NotAvailableBookEvent(savedBook.getName()));
        return savedBook;
    }

    @Override
    public BookComplexProjection getBookComplexProjectionById(Long id) {
        return bookRepository.getBookComplexProjectionById(id);
    }

    @Override
    public BookView getBookViewById(Long id) {
        return bookViewRepository.findById(id).get();
    }

    @Override
    public List<BookPreviewView> getBookPreviewView() {
        return bookPreviewViewRepository.findAll();
    }

    @Override
    public Book findWithAuthorById(Long id) {
        return bookRepository.findWithAuthorById(id).get();
    }

    @Override
    public Page<Book> getBooksWithPagination(
            Category category,
            State state,
            Long authorId,
            Boolean available,
            int page,
            int size,
            String sortBy
    ) {
        Specification<Book> specification =
                BookSpecification.filterBooks(category, state, authorId, available);

        Sort sort;

        if ("name".equalsIgnoreCase(sortBy)) {
            sort = Sort.by("name");
        } else {
            sort = Sort.by("createdAt");
        }

        Pageable pageable = PageRequest.of(page, size, sort);

        return bookRepository.findAll(specification, pageable);
    }
}
