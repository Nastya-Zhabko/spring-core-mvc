package dev.nastyazhabko.springmvchomework.exception;

import java.time.LocalDateTime;

public record ServerErrorDTO(
        String message,
        String detailedMessage,
        LocalDateTime dateTime
) {
}
