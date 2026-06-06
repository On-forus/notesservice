package com.services.notesservice.mapper;

import com.services.notesservice.dto.CreateNoteDto;
import com.services.notesservice.dto.UpdateNoteDto;
import com.services.notesservice.model.Note;

import org.mapstruct.*;

import static org.mapstruct.MappingConstants.ComponentModel.SPRING;

@Mapper(componentModel = SPRING, unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface NoteMapper {
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    Note createNoteDtoToEntity(CreateNoteDto createNoteDto);
    @Mapping(target = "id", ignore = true)
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateNoteFromDto(UpdateNoteDto updateNoteDto, @MappingTarget Note note);
}
