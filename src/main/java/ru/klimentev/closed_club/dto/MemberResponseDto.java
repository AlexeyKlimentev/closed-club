package ru.klimentev.closed_club.dto;

public record MemberResponseDto(
        Long id,
        String lastName,
        String firstName,
        String middleName
) {

}
