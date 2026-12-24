package com.taskdesk.api.exception;

public class LabelAlreadyExistsException extends RuntimeException {
    public LabelAlreadyExistsException(String message) {
        super(message);
    }
}
