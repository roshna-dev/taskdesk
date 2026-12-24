package com.taskdesk.api.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(TicketNotFoundException.class)
    public ResponseEntity<Map<String, Object>> handleTicketNotFound(TicketNotFoundException e) {
        return buildError(
                HttpStatus.NOT_FOUND,
                e.getMessage(),
                new HashMap<>());

    }

    @ExceptionHandler(InvalidStatusTransitionException.class)
    public ResponseEntity<Map<String, Object>> handleInvalidStatus(InvalidStatusTransitionException e) {
        return buildError(
                HttpStatus.CONFLICT,
                e.getMessage(),
                new HashMap<>());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValidation(MethodArgumentNotValidException e) {
        Map<String, String> fieldErrors = new HashMap<>();
        e.getBindingResult().getFieldErrors().forEach(error -> fieldErrors.put(error.getField(), error.getDefaultMessage()));
        return buildError(
                HttpStatus.BAD_REQUEST,
                "Validation Failed",
                fieldErrors);
    }

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<Map<String, Object>> handleUserNotFound(UserNotFoundException e) {
        return buildError(
                HttpStatus.NOT_FOUND,
                e.getMessage(),
                new HashMap<>()
        );
    }

    @ExceptionHandler(LabelAlreadyExistsException.class)
    public ResponseEntity<Map<String, Object>> handleAlreadyExists(LabelAlreadyExistsException e) {
        return buildError(
                HttpStatus.CONFLICT,
                e.getMessage(),
                new HashMap<>()
        );
    }

    @ExceptionHandler(InvalidLabelNameException.class)
    public ResponseEntity<Map<String, Object>> handleInvalidLabel(InvalidLabelNameException e) {
        return buildError(
                HttpStatus.BAD_REQUEST,
                e.getMessage(),
                new HashMap<>()
        );
    }

    private ResponseEntity<Map<String, Object>> buildError(HttpStatus status, String message, Map<String, String> fieldErrors) {
        Map<String, Object> response = new HashMap<>();
        response.put("status", status.value());
        response.put("error", status.getReasonPhrase());
        response.put("message", message);
        response.put("fieldErrors", fieldErrors);

        return ResponseEntity.status(status).body(response);
    }
}
