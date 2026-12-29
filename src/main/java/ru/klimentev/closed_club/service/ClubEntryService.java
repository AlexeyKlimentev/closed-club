package ru.klimentev.closed_club.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.klimentev.closed_club.dto.EntryRequestDto;
import ru.klimentev.closed_club.dto.EntryResponseDto;
import ru.klimentev.closed_club.entity.Member;
import ru.klimentev.closed_club.entity.QrCode;
import ru.klimentev.closed_club.exception.InvalidQrCodeException;
import ru.klimentev.closed_club.mapper.ClubEntryMapper;
import ru.klimentev.closed_club.repository.QrCodeRepository;

import java.util.UUID;

@Service
public class ClubEntryService {
    private final QrCodeRepository qrCodeRepository;
    private final ClubEntryMapper clubEntryMapper;

    public ClubEntryService(QrCodeRepository qrCodeRepository, ClubEntryMapper clubEntryMapper) {
        this.qrCodeRepository = qrCodeRepository;
        this.clubEntryMapper = clubEntryMapper;
    }

    @Transactional
    public EntryResponseDto enter(EntryRequestDto dto) {
        QrCode qrCode = qrCodeRepository.findByCode(dto.code())
                .orElseThrow(() -> new InvalidQrCodeException("Access denied: invalid QR code"));
        Member member = qrCode.getMember();
        UUID newCode = UUID.randomUUID();
        while (qrCodeRepository.existsByCode(newCode)) {
            newCode = UUID.randomUUID();
        }
        qrCode.setCode(newCode);
        qrCodeRepository.save(qrCode);
        return clubEntryMapper.toEntryResponseDto(member, newCode);
    }
}
