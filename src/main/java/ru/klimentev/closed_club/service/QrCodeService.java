package ru.klimentev.closed_club.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.klimentev.closed_club.dto.QrCodeRequestDto;
import ru.klimentev.closed_club.dto.QrCodeResponseDto;
import ru.klimentev.closed_club.entity.Member;
import ru.klimentev.closed_club.entity.QrCode;
import ru.klimentev.closed_club.exception.NotFoundException;
import ru.klimentev.closed_club.repository.MemberRepository;
import ru.klimentev.closed_club.repository.QrCodeRepository;

import java.util.List;
import java.util.UUID;

@Service
public class QrCodeService {
    private final QrCodeRepository qrCodeRepository;
    private final MemberRepository memberRepository;

    public QrCodeService(QrCodeRepository qrCodeRepository, MemberRepository memberRepository) {
        this.qrCodeRepository = qrCodeRepository;
        this.memberRepository = memberRepository;
    }

    @Transactional
    public QrCodeResponseDto create(QrCodeRequestDto dto) {
        Member member = memberRepository.findById(dto.memberId())
                .orElseThrow(() -> new NotFoundException("Member not found: " + dto.memberId()));

        UUID code = (dto.code() != null) ? dto.code() : UUID.randomUUID();
        if (qrCodeRepository.existsByCode(code)) {
            throw new IllegalArgumentException("Code already exists: " + code);
        }

        QrCode qrCode = new QrCode();
        qrCode.setCode(code);
        qrCode.setMember(member);
        QrCode saved = qrCodeRepository.save(qrCode);
        return toDto(saved);
    }

    @Transactional
    public QrCodeResponseDto update(Long id, QrCodeRequestDto dto) {
        QrCode qrCode = qrCodeRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("QrCode  not found: " + id));
        Member member = memberRepository.findById(dto.memberId())
                .orElseThrow(() -> new NotFoundException("Member not found: " + dto.memberId()));

        if (dto.code() != null && !dto.code().equals(qrCode.getCode())) {
            if (qrCodeRepository.existsByCode(dto.code())) {
                throw new IllegalArgumentException("Code already exists: " + dto.code());
            }
            qrCode.setCode(dto.code());
        }

        qrCode.setMember(member);
        QrCode saved = qrCodeRepository.save(qrCode);
        return toDto(saved);
    }

    @Transactional(readOnly = true)
    public List<QrCodeResponseDto> getByMemberId(Long memberId) {
        if (!memberRepository.existsById(memberId)) {
            throw new NotFoundException("Member not found: " + memberId);
        }
        return qrCodeRepository.findAllByMemberId(memberId)
                .stream()
                .map(this::toDto)
                .toList();
    }

    @Transactional
    public void delete(Long id) {
        if (!qrCodeRepository.existsById(id)) {
            throw new NotFoundException("QrCode not found: " + id);
        }
        qrCodeRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public List<QrCodeResponseDto> getAll() {
        return qrCodeRepository.findAll()
                .stream()
                .map(this::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public QrCodeResponseDto getById(Long id) {
        QrCode qrCode = qrCodeRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("QrCode not found: " + id));
        return toDto(qrCode);
    }

    private QrCodeResponseDto toDto(QrCode qrCode) {
        return new QrCodeResponseDto(
                qrCode.getId(),
                qrCode.getCode(),
                qrCode.getMember().getId()
        );
    }

}
