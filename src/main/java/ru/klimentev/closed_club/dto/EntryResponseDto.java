package ru.klimentev.closed_club.dto;

import java.util.UUID;

public record EntryResponseDto(
        String lastName,
        String firstName,
        String middleName,
        UUID newCode
) {
}
