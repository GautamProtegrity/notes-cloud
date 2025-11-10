package com.azure.notes.service;

import com.azure.notes.dto.NoteDto;

import java.util.List;

public interface NoteService {
    List<NoteDto> findAll();
    NoteDto findById(Long id);
    NoteDto create(NoteDto dto);
    NoteDto update(Long id, NoteDto dto);
    void delete(Long id);
}
