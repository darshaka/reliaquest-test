package com.reliaquest.api.exception;

import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import java.util.stream.Collectors;

@Slf4j
@ControllerAdvice
public class EmployeeControllerAdvice {

    @ExceptionHandler(ConstraintViolationException.class)
    protected ResponseEntity<ApiError> handleConstraintViolationException(ConstraintViolationException ex, WebRequest request) {
        String errorMessage = ex.getConstraintViolations().stream()
                .map(violation -> violation.getMessage())
                .collect(Collectors.joining("; "));

        log.error("Error handling: {}", errorMessage);

        String path = request.getDescription(false).replace("uri=", "");

        ApiError apiError = new ApiError(HttpStatus.BAD_REQUEST, errorMessage, path);

        return new ResponseEntity<>(apiError, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(DataAccessException.class)
    protected ResponseEntity<ApiError> handleDataAccessException(DataAccessException ex, WebRequest request) {
        String errorMessage = ex.getMessage();

        log.error("Error handling: {}", errorMessage);

        String path = request.getDescription(false).replace("uri=", "");

        ApiError apiError = new ApiError(HttpStatus.INTERNAL_SERVER_ERROR, errorMessage, path);

        return new ResponseEntity<>(apiError, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(EmployeeNotFoundException.class)
    protected ResponseEntity<ApiError> handleEmployeeNotFoundException(EmployeeNotFoundException ex, WebRequest request) {
        String errorMessage = ex.getMessage();

        log.error("Error handling: {}", errorMessage);

        String path = request.getDescription(false).replace("uri=", "");

        ApiError apiError = new ApiError(HttpStatus.NOT_FOUND, errorMessage, path);

        return new ResponseEntity<>(apiError, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(DataNotFoundException.class)
    protected ResponseEntity<ApiError> handleDataNotFoundException(DataNotFoundException ex, WebRequest request) {
        String errorMessage = ex.getMessage();

        log.error("Error handling: {}", errorMessage);

        String path = request.getDescription(false).replace("uri=", "");

        ApiError apiError = new ApiError(HttpStatus.NOT_FOUND, errorMessage, path);

        return new ResponseEntity<>(apiError, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(DuplicateEmailException.class)
    protected ResponseEntity<ApiError> handleDuplicateEmailException(DuplicateEmailException ex, WebRequest request) {
        String errorMessage = ex.getMessage();

        log.error("Error handling: {}", errorMessage);

        String path = request.getDescription(false).replace("uri=", "");

        ApiError apiError = new ApiError(HttpStatus.CONFLICT, errorMessage, path);

        return new ResponseEntity<>(apiError, HttpStatus.CONFLICT);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    protected ResponseEntity<ApiError> handleMethodArgumentNotValidException(MethodArgumentNotValidException ex, WebRequest request) {
        String errorMessage = ex.getMessage();

        log.error("Error handling: {}", errorMessage);

        String path = request.getDescription(false).replace("uri=", "");

        ApiError apiError = new ApiError(HttpStatus.BAD_REQUEST, errorMessage, path);

        return new ResponseEntity<>(apiError, HttpStatus.BAD_REQUEST);
    }
}
