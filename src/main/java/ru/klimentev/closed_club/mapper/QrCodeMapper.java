package ru.klimentev.closed_club.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ru.klimentev.closed_club.dto.QrCodeResponseDto;
import ru.klimentev.closed_club.entity.Member;
import ru.klimentev.closed_club.entity.QrCode;

import java.util.UUID;

@Mapper(componentModel = "spring")
public interface QrCodeMapper {

    @Mapping(source = "member.id", target = "memberId")
    QrCodeResponseDto toDto(QrCode qrCode);

    @Mapping(target = "id", ignore = true)
    @Mapping(source = "code", target = "code")
    @Mapping(source = "member", target = "member")
    QrCode toEntity(UUID code, Member member);
}
