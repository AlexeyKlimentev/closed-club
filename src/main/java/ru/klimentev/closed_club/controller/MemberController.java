package ru.klimentev.closed_club.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import ru.klimentev.closed_club.dto.MemberRequestDto;
import ru.klimentev.closed_club.dto.MemberResponseDto;
import ru.klimentev.closed_club.service.MemberService;

import java.util.List;

@RestController
@RequestMapping("/api/v1/members")
public class MemberController {
    private final MemberService memberService;

    public MemberController(MemberService memberService) {
        this.memberService = memberService;
    }

    @GetMapping
    public List<MemberResponseDto> getAll() {
        return memberService.getAll();
    }

    @GetMapping("/{id}")
    public MemberResponseDto getById(@PathVariable Long id) {
        return memberService.getById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MemberResponseDto create(@Valid @RequestBody MemberRequestDto dto) {
        return memberService.create(dto);
    }

    @PutMapping("/{id}")
    public MemberResponseDto update(@PathVariable Long id, @Valid @RequestBody MemberRequestDto dto) {
        return memberService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        memberService.delete(id);
    }
}
