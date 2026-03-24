package mk.ukim.finki.wp.laba.listener;

import lombok.extern.slf4j.Slf4j;
import mk.ukim.finki.wp.laba.events.NotAvailableBookEvent;
import mk.ukim.finki.wp.laba.events.RentBookEvent;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

@Component
@Slf4j
public class BookListener {

    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    @Async
    public void logBookNotAvailable(NotAvailableBookEvent event) {
        log.info("Book with name " + event.bookName() + " is not available.");
    }


    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    @Async
    public void logBookRented(RentBookEvent event) {
        log.info("Book with name " + event.bookName() + " is rented.");
    }

}
