package mk.ukim.finki.wp.laba.repository;

import mk.ukim.finki.wp.laba.model.views.BookPreviewView;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface BookPreviewViewRepository extends JpaRepository<BookPreviewView, String> {
    @Modifying
    @Query(value = "call book_preview_view()", nativeQuery = true)
    void refresh();

}
