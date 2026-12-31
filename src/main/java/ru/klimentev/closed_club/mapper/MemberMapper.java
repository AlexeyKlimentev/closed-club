package ru.klimentev.closed_club.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import ru.klimentev.closed_club.dto.MemberRequestDto;
import ru.klimentev.closed_club.dto.MemberResponseDto;
import ru.klimentev.closed_club.entity.Member;

@Mapper(componentModel = "spring")
public interface MemberMapper {

    MemberResponseDto toDto(Member member);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "qrCodes", ignore = true)
    Member toEntity(MemberRequestDto dto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "qrCodes", ignore = true)
    void updateEntity(MemberRequestDto dto, @MappingTarget Member member);
}
