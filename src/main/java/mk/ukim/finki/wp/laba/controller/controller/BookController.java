package mk.ukim.finki.wp.laba.controller.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import mk.ukim.finki.wp.laba.model.dto.CreateBookDto;
import mk.ukim.finki.wp.laba.model.dto.DisplayBookDto;
import mk.ukim.finki.wp.laba.model.enums.Category;
import mk.ukim.finki.wp.laba.model.enums.State;
import mk.ukim.finki.wp.laba.model.projections.BookComplexProjection;
import mk.ukim.finki.wp.laba.model.views.BookPreviewView;
import mk.ukim.finki.wp.laba.model.views.BookView;
import mk.ukim.finki.wp.laba.service.application.BookApplicationService;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class BookController {

    private final BookApplicationService bookApplicationService;

    @PostMapping("/book")
    public ResponseEntity<DisplayBookDto> addBook(@RequestBody @Valid CreateBookDto createBookDto) {
        DisplayBookDto book = bookApplicationService.addBook(createBookDto);
        return ResponseEntity.ok(book);
    }

    @PutMapping("/{id}/book")
    public ResponseEntity<DisplayBookDto> editBook(@PathVariable Long id, @RequestBody @Valid CreateBookDto createBookDto) {
        DisplayBookDto book = bookApplicationService.editBook(id, createBookDto);
        return ResponseEntity.ok(book);
    }

    @DeleteMapping("/{id}/book")
    public ResponseEntity<DisplayBookDto> deleteBook(@PathVariable Long id) {
        DisplayBookDto book = bookApplicationService.deleteBook(id);
        return ResponseEntity.ok(book);
    }


    @PutMapping("/{id}/book/unavailable")
    public ResponseEntity<DisplayBookDto> makeBookUnavailable(@PathVariable Long id) {
        DisplayBookDto book = bookApplicationService.makeBookUnavailable(id);
        return ResponseEntity.ok(book);
    }

    @GetMapping("/projection/{id}")
    public ResponseEntity<BookComplexProjection> getBookInformationWithProjection(@PathVariable Long id) {
        return ResponseEntity.ok(bookApplicationService.getBookComplexProjectionById(id));
    }

    @GetMapping("/view/{id}")
    public ResponseEntity<BookView> getBookInformationWithView(@PathVariable Long id) {
        return ResponseEntity.ok(bookApplicationService.getBookViewById(id));
    }

    @GetMapping("/preview-view")
    public ResponseEntity<List<BookPreviewView>> getBookPreviewView() {
        return ResponseEntity.ok(bookApplicationService.getBookPreviewView());
    }

    @GetMapping("/entity-graph/{id}")
    public ResponseEntity<DisplayBookDto> findWithAuthorById(@PathVariable Long id) {
        return ResponseEntity.ok(bookApplicationService.findWithAuthorById(id));
    }

    @GetMapping("/pagination")
    public ResponseEntity<Page<DisplayBookDto>> getBooksWithPagination(
            @RequestParam(required = false) Category category,
            @RequestParam(required = false) State state,
            @RequestParam(required = false) Long authorId,
            @RequestParam(required = false) Boolean available,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "name") String sortBy
    ) {
        return ResponseEntity.ok(bookApplicationService.getBooksWithPagination(
                category, state, authorId, available, page, size, sortBy));
    }
}
