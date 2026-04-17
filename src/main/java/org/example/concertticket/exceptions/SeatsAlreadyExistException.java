package org.example.concertticket.exceptions;

import org.example.concertticket.dto.error.ErrorType;

public class SeatsAlreadyExistException extends AbstractServiceException{

    private static final ErrorType errorType = ErrorType.SEATS_ALREADY_EXIST;

    public SeatsAlreadyExistException() {
        super(errorType, "Seats for this concert have already been generated!");
    }
}
