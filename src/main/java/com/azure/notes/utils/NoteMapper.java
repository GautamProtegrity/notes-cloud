package com.azure.notes.utils;

import com.azure.notes.dto.NoteDto;
import com.azure.notes.model.Note;

public final class NoteMapper {

    private NoteMapper() {}

    public static NoteDto toDto(Note note) {
        if (note == null) return null;
        NoteDto dto = new NoteDto();
        dto.setId(note.getId());
        dto.setTitle(note.getTitle());
        dto.setContent(note.getContent());
        dto.setCreatedAt(note.getCreatedAt());
        dto.setUpdatedAt(note.getUpdatedAt());
        return dto;
    }

    public static Note toEntity(NoteDto dto) {
        if (dto == null) return null;
        Note note = new Note();
        note.setId(dto.getId());
        note.setTitle(dto.getTitle());
        note.setContent(dto.getContent());
        // createdAt/updatedAt handled by entity lifecycle
        return note;
    }

    public static void updateEntityFromDto(NoteDto dto, Note entity) {
        if (dto == null || entity == null) return;
        entity.setTitle(dto.getTitle());
        entity.setContent(dto.getContent());
    }
}
