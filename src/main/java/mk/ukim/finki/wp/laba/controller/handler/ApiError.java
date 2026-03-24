package mk.ukim.finki.wp.laba.controller.handler;

import java.time.LocalDateTime;

public record ApiError(Integer status, String message, LocalDateTime timestamp) {

    public static ApiError of(Integer status, String message) {
        return new ApiError(status, message, LocalDateTime.now());
    }
}
