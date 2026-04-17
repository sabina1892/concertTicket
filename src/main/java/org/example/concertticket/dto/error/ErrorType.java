package org.example.concertticket.dto.error;

public enum ErrorType {
    SEATS_ALREADY_EXIST,
    SEATS_ALREADY_RESERVED,
    EMAIL_ALREADY_EXIST,
    PHONE_ALREADY_EXIST,
    INVALID_TOKEN,
    NOT_FOUND,
    VALIDATION_ERROR,
    INTERNAL_SERVER_ERROR
}
