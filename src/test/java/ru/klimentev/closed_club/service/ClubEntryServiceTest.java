package ru.klimentev.closed_club.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import ru.klimentev.closed_club.dto.*;
import ru.klimentev.closed_club.exception.InvalidQrCodeException;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
public class ClubEntryServiceTest {
    @Autowired
    private ClubEntryService clubEntryService;

    @Autowired
    private MemberService memberService;

    @Autowired
    private QrCodeService qrCodeService;

    @Test
    void enterWithValidQrCode_shouldReturnMemberFioAndRotateCode() {
        // 1. Arrange (подготовка)
        MemberResponseDto member = memberService.create(new MemberRequestDto("Сидоров", "Сергей", "Петрович"));
        QrCodeResponseDto qr = qrCodeService.create(new QrCodeRequestDto(member.id(), null));
        UUID oldCode = qr.code();

        // 2. Act (действие)
        EntryResponseDto response = clubEntryService.enter(new EntryRequestDto(oldCode));

        // 3. Assert (проверка)
        assertEquals("Сидоров", response.lastName());
        assertEquals("Сергей", response.firstName());
        assertEquals("Петрович", response.middleName());
        assertNotNull(response.newCode());
        assertNotEquals(oldCode, response.newCode());
        assertThrows(InvalidQrCodeException.class, () -> clubEntryService.enter(new EntryRequestDto(oldCode)));



    }

    @Test
    void enterWithUnknownQrCode_shouldThrowException() {
        assertThrows(InvalidQrCodeException.class, () -> clubEntryService.enter(new EntryRequestDto(UUID.randomUUID())));
    }
}
