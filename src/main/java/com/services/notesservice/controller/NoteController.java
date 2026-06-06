package com.services.notesservice.controller;

import com.services.notesservice.dto.CreateNoteDto;
import com.services.notesservice.dto.UpdateNoteDto;
import com.services.notesservice.model.Note;
import com.services.notesservice.service.NoteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/note")
@RequiredArgsConstructor
@Slf4j
@Validated
public class NoteController {

    private final NoteService noteService;
    @PostMapping
    public ResponseEntity<Note> createNote(@RequestBody @Valid CreateNoteDto createNoteDto) {

        Note note = noteService.createNote(createNoteDto);
        log.info("Note create, id: {}", note.getId());
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(note);
    }

    @GetMapping("{id}")
    public ResponseEntity<Note> getNote(@PathVariable long id) {
        log.info("Get note, id: {}", id);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(noteService.getNoteById(id));
    }

    @PatchMapping("{id}")
    public ResponseEntity<Note> updateNote(@PathVariable long id,
                                           @RequestBody @Valid UpdateNoteDto updateNoteDto) {

        log.info("Update note, id: {}, data: {}", id, updateNoteDto);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(noteService.updateNote(id, updateNoteDto));
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteNote(@PathVariable long id){
        log.info("Delete note, id: {}", id);

        return ResponseEntity
                .status(HttpStatus.NO_CONTENT).build();
    }

    @GetMapping("/notes")
    public ResponseEntity<List<Note>> getListNote(@RequestParam String tag){
        log.info("Get list notes, by tag: {}", tag);
        return ResponseEntity.
                status(HttpStatus.OK)
                .body(noteService.getNotesByTag(tag));
    }
}
