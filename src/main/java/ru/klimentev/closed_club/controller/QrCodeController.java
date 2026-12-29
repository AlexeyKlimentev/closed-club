package ru.klimentev.closed_club.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import ru.klimentev.closed_club.dto.QrCodeRequestDto;
import ru.klimentev.closed_club.dto.QrCodeResponseDto;
import ru.klimentev.closed_club.service.QrCodeService;

import java.util.List;

@RestController
@RequestMapping("/api/v1/qr-codes")
public class QrCodeController {
    private final QrCodeService qrCodeService;

    public QrCodeController(QrCodeService qrCodeService) {
        this.qrCodeService = qrCodeService;
    }

    @GetMapping
    public List<QrCodeResponseDto> getAll() {
        return qrCodeService.getAll();
    }

    @GetMapping("/{id}")
    public QrCodeResponseDto getById(@PathVariable Long id) {
        return qrCodeService.getById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public QrCodeResponseDto create(@Valid @RequestBody QrCodeRequestDto dto) {
        return qrCodeService.create(dto);
    }

    @PutMapping("/{id}")
    public QrCodeResponseDto update(@PathVariable Long id, @Valid @RequestBody QrCodeRequestDto dto) {
        return qrCodeService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        qrCodeService.delete(id);
    }

    @GetMapping("/member/{memberId}")
    public List<QrCodeResponseDto> getByMemberId(@PathVariable Long memberId) {
        return qrCodeService.getByMemberId(memberId);
    }


}
