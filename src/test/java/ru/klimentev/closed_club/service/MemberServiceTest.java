package ru.klimentev.closed_club.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import ru.klimentev.closed_club.dto.MemberRequestDto;
import ru.klimentev.closed_club.dto.MemberResponseDto;
import ru.klimentev.closed_club.exception.MemberNotFoundException;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
public class MemberServiceTest {
    @Autowired
    private MemberService memberService;

    @Test
    void createAndGetById_shouldSaveAndReturnMember() {
        MemberResponseDto created = memberService.create(new MemberRequestDto("Кузнецов", "Олег", "Игоревич"));

        MemberResponseDto found = memberService.getById(created.id());

        assertNotNull(created.id());
        assertEquals("Кузнецов", found.lastName());
        assertEquals("Олег", found.firstName());
        assertEquals("Игоревич", found.middleName());

    }

    @Test
    void update_shouldChangeMemberFields() {
        MemberResponseDto created = memberService.create(new MemberRequestDto("Кузин", "Иван", "Игоревич"));

        MemberResponseDto updated = memberService.update(created.id(), new MemberRequestDto("Новиков", "Иван", "Олегович"));

        assertNotNull(created.id());
        assertEquals("Новиков", updated.lastName());
        assertEquals("Иван", updated.firstName());
        assertEquals("Олегович", updated.middleName());

    }

    @Test
    void delete_shouldRemoveMember() {
        MemberResponseDto created = memberService.create(new MemberRequestDto("Кузин", "Иван", "Игоревич"));

        memberService.delete(created.id());

        assertThrows(MemberNotFoundException.class, () -> memberService.getById(created.id()));
    }

    @Test
    void getById_whenNotFound_shouldThrowException() {
        assertThrows(MemberNotFoundException.class, () -> memberService.getById(999999L));
    }

}
