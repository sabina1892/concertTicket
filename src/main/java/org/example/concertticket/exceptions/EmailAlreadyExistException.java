package org.example.concertticket.exceptions;

import org.example.concertticket.dto.error.ErrorType;

public class EmailAlreadyExistException extends AbstractServiceException {
    private static final ErrorType errorType = ErrorType.EMAIL_ALREADY_EXIST;

    public EmailAlreadyExistException() {
        super(errorType, "Email already exist");
    }
}
