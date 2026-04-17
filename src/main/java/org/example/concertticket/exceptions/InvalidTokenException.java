package org.example.concertticket.exceptions;

import org.example.concertticket.dto.error.ErrorType;

public class InvalidTokenException extends AbstractServiceException {
    private static final ErrorType errorType = ErrorType.INVALID_TOKEN;

    public InvalidTokenException() {
        super(errorType, "Token is not valid");
    }
}
