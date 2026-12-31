package ru.klimentev.closed_club.exception;

public class QrCodeNotFoundException extends RuntimeException {
    public QrCodeNotFoundException(Long id) {
        super("QR code not found: " + id);
    }
}
