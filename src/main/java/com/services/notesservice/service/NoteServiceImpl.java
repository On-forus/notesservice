package com.services.notesservice.service;

import com.services.notesservice.dto.CreateNoteDto;
import com.services.notesservice.dto.UpdateNoteDto;
import com.services.notesservice.exceptions.NoteNotFoundException;
import com.services.notesservice.mapper.NoteMapper;
import com.services.notesservice.model.Note;
import com.services.notesservice.repository.NoteRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class NoteServiceImpl implements NoteService {

    private final NoteRepository noteRepository;
    private final NoteMapper noteMapper;

    @Override
    @Transactional
    public Note createNote(CreateNoteDto createNoteDto) {
        Note note = noteMapper.createNoteDtoToEntity(createNoteDto);
        note.setCreatedAt(LocalDateTime.now());
        return noteRepository.save(note);
    }

    @Override
    @Transactional(readOnly = true)
    public Note getNoteById(long id) {
        return noteRepository
                .findById(id)
                .orElseThrow(() ->
                        new NoteNotFoundException("Note with id " + id + " not found"));
    }

    @Override
    @Transactional
    public Note updateNote(long id, UpdateNoteDto updateNoteDto) {

        Note note = noteRepository.findById(id).orElseThrow(() -> new NoteNotFoundException("Note with id " + id + " not found"));

        noteMapper.updateNoteFromDto(updateNoteDto, note);

        return note;
    }

    @Override
    public void deleteNote(long id) {
        noteRepository.deleteById(id);
    }

    @Override
    public List<Note> getNotesByTag(String tag) {
        return noteRepository.findAllByTag(tag);
    }
}
