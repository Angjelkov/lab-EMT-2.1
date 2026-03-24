package mk.ukim.finki.wp.laba.model.dto;

import java.util.List;

public record DisplayBookHistoryDto(
        Long id,
        Long bookId,
        List<String> description
) {}
