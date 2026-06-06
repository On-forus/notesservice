package com.services.notesservice.dto;

import jakarta.validation.constraints.NotNull;

public record CreateNoteDto(
        @NotNull
        String title,
        @NotNull
        String content,
        @NotNull
        String tag
) {
}
