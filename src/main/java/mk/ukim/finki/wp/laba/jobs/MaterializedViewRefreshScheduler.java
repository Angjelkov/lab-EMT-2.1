package mk.ukim.finki.wp.laba.jobs;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import mk.ukim.finki.wp.laba.repository.BookPreviewViewRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@Slf4j
@RequiredArgsConstructor
public class MaterializedViewRefreshScheduler {
    private final BookPreviewViewRepository bookPreviewViewRepository;


    @Scheduled(cron = "* * * * * *")
    @Transactional
    public void refreshProductCatalogView() {
        log.info("Refreshing BOOK_PREVIEW_VIEW...");
        bookPreviewViewRepository.refresh();
        log.info("BOOK_PREVIEW_VIEW successfully refreshed.");
    }
}

