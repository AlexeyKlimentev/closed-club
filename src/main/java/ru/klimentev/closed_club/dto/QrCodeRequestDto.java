package ru.klimentev.closed_club.dto;
import jakarta.validation.constraints.NotNull;
import java.util.UUID;

public record QrCodeRequestDto(
        @NotNull Long memberId,
        UUID code
) {
}
