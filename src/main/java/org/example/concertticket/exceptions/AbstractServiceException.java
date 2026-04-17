package org.example.concertticket.exceptions;

import lombok.Getter;
import org.example.concertticket.dto.error.ErrorType;

@Getter
public abstract class AbstractServiceException extends RuntimeException {
    private final ErrorType errorType;

    protected AbstractServiceException(ErrorType errorType, String message) {
        super(message);
        this.errorType = errorType;
    }
}
