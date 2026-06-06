package com.services.notesservice.service;

import com.services.notesservice.dto.CreateNoteDto;
import com.services.notesservice.dto.UpdateNoteDto;
import com.services.notesservice.model.Note;
import org.springframework.stereotype.Service;

import java.util.List;

public interface NoteService {
    Note createNote(CreateNoteDto createNoteDto);
    Note getNoteById(long id);
    Note updateNote(long id, UpdateNoteDto updateNoteDto);
    void deleteNote(long id);
    List<Note> getNotesByTag(String tag);

}
