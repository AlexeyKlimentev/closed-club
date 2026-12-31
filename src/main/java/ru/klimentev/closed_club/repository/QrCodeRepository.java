package ru.klimentev.closed_club.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.klimentev.closed_club.entity.QrCode;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface QrCodeRepository extends JpaRepository<QrCode, Long> {
    Optional<QrCode> findByCode(UUID code);
    List<QrCode> findAllByMemberId(Long memberId);
    boolean existsByCode(UUID code);
}
