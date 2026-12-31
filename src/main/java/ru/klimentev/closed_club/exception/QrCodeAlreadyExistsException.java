package ru.klimentev.closed_club.exception;

import java.util.UUID;

public class QrCodeAlreadyExistsException extends RuntimeException {
    public QrCodeAlreadyExistsException(UUID code) {
        super("QR code already exists: " + code);
    }
}
