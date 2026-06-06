package com.services.notesservice.exceptions;

public class NoteValidationException extends RuntimeException {
    public NoteValidationException(String message) {
        super(message);
    }
}
