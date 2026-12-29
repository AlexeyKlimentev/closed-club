package ru.klimentev.closed_club.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.klimentev.closed_club.dto.MemberRequestDto;
import ru.klimentev.closed_club.dto.MemberResponseDto;
import ru.klimentev.closed_club.entity.Member;
import ru.klimentev.closed_club.exception.MemberNotFoundException;
import ru.klimentev.closed_club.mapper.MemberMapper;
import ru.klimentev.closed_club.repository.MemberRepository;

import java.util.List;

@Service
public class MemberService {
    private final MemberRepository repository;
    private final MemberMapper mapper;

    public MemberService(MemberRepository repository, MemberMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Transactional
    public MemberResponseDto create(MemberRequestDto dto) {
        Member member = mapper.toEntity(dto);
        Member saved = repository.save(member);
        return mapper.toDto(saved);
    }

    @Transactional
    public MemberResponseDto update(Long id, MemberRequestDto dto) {
        Member member = repository.findById(id)
                .orElseThrow(() -> new MemberNotFoundException(id));
        mapper.updateEntity(dto, member);
        Member saved = repository.save(member);
        return mapper.toDto(saved);
    }

    @Transactional
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new MemberNotFoundException(id);
        }
        repository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public List<MemberResponseDto> getAll() {
        return repository.findAll()
                .stream()
                .map(mapper::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public MemberResponseDto getById(Long id) {
        Member member = repository.findById(id)
                .orElseThrow(() -> new MemberNotFoundException(id));
        return mapper.toDto(member);
    }
}
