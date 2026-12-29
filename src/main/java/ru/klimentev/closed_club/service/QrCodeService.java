package ru.klimentev.closed_club.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.klimentev.closed_club.dto.QrCodeRequestDto;
import ru.klimentev.closed_club.dto.QrCodeResponseDto;
import ru.klimentev.closed_club.entity.Member;
import ru.klimentev.closed_club.entity.QrCode;
import ru.klimentev.closed_club.exception.MemberNotFoundException;
import ru.klimentev.closed_club.exception.QrCodeAlreadyExistsException;
import ru.klimentev.closed_club.exception.QrCodeNotFoundException;
import ru.klimentev.closed_club.mapper.QrCodeMapper;
import ru.klimentev.closed_club.repository.MemberRepository;
import ru.klimentev.closed_club.repository.QrCodeRepository;

import java.util.List;
import java.util.UUID;

@Service
public class QrCodeService {
    private final QrCodeRepository qrCodeRepository;
    private final MemberRepository memberRepository;
    private final QrCodeMapper qrCodeMapper;

    public QrCodeService(
            QrCodeRepository qrCodeRepository,
            MemberRepository memberRepository,
            QrCodeMapper qrCodeMapper
    ) {
        this.qrCodeRepository = qrCodeRepository;
        this.memberRepository = memberRepository;
        this.qrCodeMapper = qrCodeMapper;
    }

    @Transactional
    public QrCodeResponseDto create(QrCodeRequestDto dto) {
        Member member = memberRepository.findById(dto.memberId())
                .orElseThrow(() -> new MemberNotFoundException(dto.memberId()));

        UUID code = (dto.code() != null) ? dto.code() : UUID.randomUUID();
        if (qrCodeRepository.existsByCode(code)) {
            throw new QrCodeAlreadyExistsException(code);
        }

        QrCode qrCode = qrCodeMapper.toEntity(code, member);
        QrCode saved = qrCodeRepository.save(qrCode);
        return qrCodeMapper.toDto(saved);
    }

    @Transactional
    public QrCodeResponseDto update(Long id, QrCodeRequestDto dto) {
        QrCode qrCode = qrCodeRepository.findById(id)
                .orElseThrow(() -> new QrCodeNotFoundException(id));
        Member member = memberRepository.findById(dto.memberId())
                .orElseThrow(() -> new MemberNotFoundException(dto.memberId()));

        if (dto.code() != null && !dto.code().equals(qrCode.getCode())) {
            if (qrCodeRepository.existsByCode(dto.code())) {
                throw new QrCodeAlreadyExistsException(dto.code());
            }
            qrCode.setCode(dto.code());
        }

        qrCode.setMember(member);
        QrCode saved = qrCodeRepository.save(qrCode);
        return qrCodeMapper.toDto(saved);
    }

    @Transactional(readOnly = true)
    public List<QrCodeResponseDto> getByMemberId(Long memberId) {
        if (!memberRepository.existsById(memberId)) {
            throw new MemberNotFoundException(memberId);
        }
        return qrCodeRepository.findAllByMemberId(memberId)
                .stream()
                .map(qrCodeMapper::toDto)
                .toList();
    }

    @Transactional
    public void delete(Long id) {
        if (!qrCodeRepository.existsById(id)) {
            throw new QrCodeNotFoundException(id);
        }
        qrCodeRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public List<QrCodeResponseDto> getAll() {
        return qrCodeRepository.findAll()
                .stream()
                .map(qrCodeMapper::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public QrCodeResponseDto getById(Long id) {
        QrCode qrCode = qrCodeRepository.findById(id)
                .orElseThrow(() -> new QrCodeNotFoundException(id));
        return qrCodeMapper.toDto(qrCode);
    }
}
