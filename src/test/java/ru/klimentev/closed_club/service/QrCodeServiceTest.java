package ru.klimentev.closed_club.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import ru.klimentev.closed_club.dto.MemberRequestDto;
import ru.klimentev.closed_club.dto.MemberResponseDto;
import ru.klimentev.closed_club.dto.QrCodeRequestDto;
import ru.klimentev.closed_club.dto.QrCodeResponseDto;
import ru.klimentev.closed_club.exception.MemberNotFoundException;
import ru.klimentev.closed_club.exception.QrCodeAlreadyExistsException;
import ru.klimentev.closed_club.exception.QrCodeNotFoundException;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
public class QrCodeServiceTest {
    @Autowired
    private QrCodeService qrCodeService;

    @Autowired
    private MemberService memberService;

    @Test
    void createWithoutCode_shouldGenerateUuid() {
        MemberResponseDto member = memberService.create(new MemberRequestDto("Сидоров", "Сергей", "Петрович"));
        QrCodeResponseDto qr = qrCodeService.create(new QrCodeRequestDto(member.id(), null));

        assertNotNull(qr.id());
        assertNotNull(qr.code());
        assertEquals(member.id(), qr.memberId());

    }

    @Test
    void createDuplicateCode_shouldThrowAlreadyExistsException() {
        MemberResponseDto member = memberService.create(new MemberRequestDto("Сидов", "Андрей", "Петрович"));
        UUID code = UUID.randomUUID();
        qrCodeService.create(new QrCodeRequestDto(member.id(), code));

        assertThrows(QrCodeAlreadyExistsException.class, () -> qrCodeService.create(new QrCodeRequestDto(member.id(), code)));
    }

    @Test
    void createForUnknownMember_shouldThrowMemberNotFoundException() {
        assertThrows(MemberNotFoundException.class, () -> qrCodeService.create(new QrCodeRequestDto(999999L, null)));
    }

    @Test
    void delete_shouldRemoveQrCode() {
        MemberResponseDto member = memberService.create(new MemberRequestDto("Рохин", "Юрий", "Иванович"));
        QrCodeResponseDto qr = qrCodeService.create(new QrCodeRequestDto(member.id(), null));

        qrCodeService.delete(qr.id());

        assertThrows(QrCodeNotFoundException.class, () -> qrCodeService.getById(qr.id()));
    }

}
