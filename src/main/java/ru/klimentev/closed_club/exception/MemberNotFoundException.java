package ru.klimentev.closed_club.exception;

public class MemberNotFoundException extends RuntimeException {
    public MemberNotFoundException(Long id) {
        super("Member not found: " + id);
    }
}
