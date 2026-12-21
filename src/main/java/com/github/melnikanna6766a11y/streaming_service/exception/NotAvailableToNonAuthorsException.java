package com.github.melnikanna6766a11y.streaming_service.exception;

public class NotAvailableToNonAuthorsException extends RuntimeException {
    public NotAvailableToNonAuthorsException(String message) {
        super(message);
    }

    public NotAvailableToNonAuthorsException() {
        super("Only the author can add a track to their album");
    }
}
