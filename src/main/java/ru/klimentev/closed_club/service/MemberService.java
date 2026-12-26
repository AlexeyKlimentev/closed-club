package ru.klimentev.closed_club.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.klimentev.closed_club.dto.MemberRequestDto;
import ru.klimentev.closed_club.dto.MemberResponseDto;
import ru.klimentev.closed_club.entity.Member;
import ru.klimentev.closed_club.exception.NotFoundException;
import ru.klimentev.closed_club.repository.MemberRepository;

import java.util.List;

@Service
public class MemberService {
    private final MemberRepository repository;

    public MemberService(MemberRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public MemberResponseDto create(MemberRequestDto dto) {
        Member member = new Member();
        member.setLastName(dto.lastName());
        member.setFirstName(dto.firstName());
        member.setMiddleName(dto.middleName());
        Member saved = repository.save(member);
        return toDto(saved);
    }

    @Transactional
    public MemberResponseDto update(Long id, MemberRequestDto dto) {
        Member member = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Member not found: " + id));
        member.setLastName(dto.lastName());
        member.setFirstName(dto.firstName());
        member.setMiddleName(dto.middleName());
        Member saved = repository.save(member);
        return toDto(saved);
    }

    @Transactional
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new NotFoundException("Member not found: " + id);
        }
        repository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public List<MemberResponseDto> getAll() {
        return repository.findAll()
                .stream()
                .map(this::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public MemberResponseDto getById(Long id) {
        Member member = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Member not found: " + id));
        return toDto(member);
    }

    private MemberResponseDto toDto(Member member) {
        return  new MemberResponseDto(
                member.getId(),
                member.getLastName(),
                member.getFirstName(),
                member.getMiddleName()
        );
    }
}