package com.services.notesservice.controller;

import com.services.notesservice.dto.ErrorResponse;
import com.services.notesservice.exceptions.NoteNotFoundException;
import com.services.notesservice.exceptions.NoteValidationException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.ZoneId;
import java.time.ZonedDateTime;

@RestControllerAdvice
public class NoteControllerExceptionHandler {
    private static final String EUROPE_MOSCOW = "Europe/Moscow";

    @ExceptionHandler(NoteNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponse handleRequestNotFound(NoteNotFoundException exception) {
        return ErrorResponse.builder()
                .statusCode(HttpStatus.NOT_FOUND.value())
                .message(exception.getMessage())
                .zonedDateTime(ZonedDateTime.now().withZoneSameInstant(ZoneId.of(EUROPE_MOSCOW)))
                .build();
    }

    @ExceptionHandler(NoteValidationException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponse handleRequestNotValid(NoteValidationException exception) {
        return ErrorResponse.builder()
                .statusCode(HttpStatus.BAD_REQUEST.value())
                .message(exception.getMessage())
                .zonedDateTime(ZonedDateTime.now().withZoneSameInstant(ZoneId.of(EUROPE_MOSCOW)))
                .build();
    }
}
