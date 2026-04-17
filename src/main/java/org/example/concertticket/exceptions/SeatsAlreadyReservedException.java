package org.example.concertticket.exceptions;

import org.example.concertticket.dto.error.ErrorType;

public class SeatsAlreadyReservedException extends AbstractServiceException{

    private static final ErrorType errorType = ErrorType.SEATS_ALREADY_RESERVED;

    public SeatsAlreadyReservedException() {
        super(errorType, "Seat was reserved");
    }
}
