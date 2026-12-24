package com.taskdesk.api.exception;

public class InvalidLabelNameException extends RuntimeException {
    public InvalidLabelNameException(String message) {
        super(message);
    }
}
