package org.example.concertticket.controller;

import jakarta.persistence.EntityNotFoundException;
import lombok.extern.slf4j.Slf4j;
import org.example.concertticket.dto.error.ApiError;
import org.example.concertticket.dto.error.ErrorType;
import org.example.concertticket.exceptions.AbstractServiceException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.stream.Collectors;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(AbstractServiceException.class)
    public ResponseEntity<ApiError> handleServiceException(AbstractServiceException ex) {
        log.warn("Service exception: {} - {}", ex.getErrorType(), ex.getMessage());

        HttpStatus status = (ex.getErrorType() == ErrorType.SEATS_ALREADY_EXIST)
                ? HttpStatus.CONFLICT : HttpStatus.BAD_REQUEST;

        return buildResponse(ex.getMessage(), ex.getErrorType(), status);
    }

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<ApiError> handleNotFound(EntityNotFoundException ex) {
        log.error("Resource not found: {}", ex.getMessage());
        return buildResponse(ex.getMessage(), ErrorType.NOT_FOUND, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiError> handleValidation(MethodArgumentNotValidException ex) {
        String details = ex.getBindingResult().getFieldErrors().stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .collect(Collectors.joining(", "));

        return buildResponse("Validation failed: " + details, ErrorType.VALIDATION_ERROR, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiError> handleGenericException(Exception ex) {
        log.error("Unexpected system error: ", ex);
        return buildResponse("An unexpected error occurred", ErrorType.INTERNAL_SERVER_ERROR, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    private ResponseEntity<ApiError> buildResponse(String message, ErrorType type, HttpStatus status) {
        ApiError apiError = ApiError.builder()
                .dateTime(Instant.now())
                .errorMessage(message)
                .errorType(type)
                .build();
        return ResponseEntity.status(status).body(apiError);
    }
}
