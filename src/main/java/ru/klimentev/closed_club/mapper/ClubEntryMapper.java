package ru.klimentev.closed_club.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ru.klimentev.closed_club.dto.EntryResponseDto;
import ru.klimentev.closed_club.entity.Member;

import java.util.UUID;

@Mapper(componentModel = "spring")
public interface ClubEntryMapper {

    @Mapping(source = "member.lastName", target = "lastName")
    @Mapping(source = "member.firstName", target = "firstName")
    @Mapping(source = "member.middleName", target = "middleName")
    @Mapping(source = "newCode", target = "newCode")
    EntryResponseDto toEntryResponseDto(Member member, UUID newCode);
}
