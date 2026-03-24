package mk.ukim.finki.wp.laba.service.application;

import mk.ukim.finki.wp.laba.model.dto.DisplayBookHistoryDto;

public interface BookHistoryApplicationService {
    DisplayBookHistoryDto logAction(Long bookId, String action);
}
