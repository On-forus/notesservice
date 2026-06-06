package com.services.notesservice.serviceTest;

import com.services.notesservice.dto.CreateNoteDto;
import com.services.notesservice.exceptions.NoteNotFoundException;
import com.services.notesservice.mapper.NoteMapper;
import com.services.notesservice.mapper.NoteMapperImpl;
import com.services.notesservice.model.Note;
import com.services.notesservice.repository.NoteRepository;
import com.services.notesservice.service.NoteService;
import com.services.notesservice.service.NoteServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class NoteServiceTest {
    @Mock
    private NoteRepository noteRepository;

    @InjectMocks
    private NoteServiceImpl noteService;

    @Spy
    private NoteMapper noteMapper = new NoteMapperImpl();


    @Test
    void createNote_ShouldSaveAndReturnNote(){

        //given
        CreateNoteDto createNoteDto = new CreateNoteDto("Title", "SuperContent", "news");

        Note noteToSave = Note.builder()
                .id(null)
                .title("Title")
                .content("SuperContent")
                .tag("news")
                .createdAt(null)
                .build();

        Note savedNote = Note.builder()
                .id(1L)
                .title("Title")
                .content("SuperContent")
                .tag("news")
                .createdAt(LocalDateTime.now())
                .build();

        when(noteMapper.createNoteDtoToEntity(createNoteDto)).thenReturn(noteToSave);
        when(noteRepository.save(any(Note.class))).thenReturn(savedNote);

        //when

        Note note = noteService.createNote(createNoteDto);

        //then

        assertNotNull(note.getId());
        assertNotNull(note);
        assertEquals("SuperContent", note.getContent());

    }

    @Test
    void getNoteById_shouldFindNote_whenExists(){
        Note note = mock(Note.class);
        when(noteRepository.findById(1L)).thenReturn(Optional.of(note));

        Note actual = noteService.getNoteById(1L);

        assertNotNull(actual);
        assertEquals(note, actual);
        verify(noteRepository).findById(1L);
    }

    @Test
    void getNoteById_shouldThrowNotFoundException_whenDoesNot(){
        when(noteRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(NoteNotFoundException.class, ()->{
            noteService.getNoteById(1L);
        });
    }

}
