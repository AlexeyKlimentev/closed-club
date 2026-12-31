package ru.klimentev.closed_club.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.klimentev.closed_club.entity.Member;

public interface MemberRepository extends JpaRepository<Member, Long> {

}
