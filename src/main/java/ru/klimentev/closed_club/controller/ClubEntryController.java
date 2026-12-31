package ru.klimentev.closed_club.controller;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.klimentev.closed_club.dto.EntryRequestDto;
import ru.klimentev.closed_club.dto.EntryResponseDto;
import ru.klimentev.closed_club.service.ClubEntryService;

@RestController
@RequestMapping("/api/v1/entry")
public class ClubEntryController {
    private final ClubEntryService clubEntryService;

    public ClubEntryController(ClubEntryService clubEntryService) {
        this.clubEntryService = clubEntryService;
    }

    @PostMapping
    public EntryResponseDto enter(@Valid @RequestBody EntryRequestDto dto) {
        return clubEntryService.enter(dto);
    }

}
