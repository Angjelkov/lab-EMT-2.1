package mk.ukim.finki.wp.laba.service.application.impl;

import mk.ukim.finki.wp.laba.model.domain.BookHistory;
import mk.ukim.finki.wp.laba.model.dto.DisplayBookHistoryDto;
import mk.ukim.finki.wp.laba.repository.BookHistoryRepository;
import mk.ukim.finki.wp.laba.service.application.BookHistoryApplicationService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class BookHistoryApplicationServiceImpl implements BookHistoryApplicationService {

    private final BookHistoryRepository repository;

    public BookHistoryApplicationServiceImpl(BookHistoryRepository repository) {
        this.repository = repository;
    }

    @Override
    public DisplayBookHistoryDto logAction(Long bookId, String action) {

        String message = action + " book with id " + bookId +
                " at " + LocalDateTime.now();

        BookHistory history = new BookHistory();
        history.setBookId(bookId);
        history.setDescription(List.of(message));

        BookHistory saved = repository.save(history);

        return new DisplayBookHistoryDto(
                saved.getId(),
                saved.getBookId(),
                saved.getDescription()
        );
    }
}
