package ru.klimentev.closed_club.dto;

import java.time.Instant;

public record ErrorResponseDto(
        int status,
        String message,
        Instant timestamp
) {
}
