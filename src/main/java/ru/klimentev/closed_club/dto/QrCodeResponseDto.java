package ru.klimentev.closed_club.dto;
import java.util.UUID;

public record QrCodeResponseDto(
        Long id,
        UUID code,
        Long memberId
) {
}
