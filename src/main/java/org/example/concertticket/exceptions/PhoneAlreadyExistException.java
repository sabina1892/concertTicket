package org.example.concertticket.exceptions;

import org.example.concertticket.dto.error.ErrorType;

public class PhoneAlreadyExistException extends AbstractServiceException{
    private static final ErrorType errorType = ErrorType.PHONE_ALREADY_EXIST;

    public PhoneAlreadyExistException() {
        super(errorType, "Phone already exist");
    }
}
