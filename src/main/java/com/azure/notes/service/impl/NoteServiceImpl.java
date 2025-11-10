package com.azure.notes.service.impl;

import com.azure.notes.dto.NoteDto;
import com.azure.notes.exception.ResourceNotFoundException;
import com.azure.notes.model.Note;
import com.azure.notes.repository.NoteRepository;
import com.azure.notes.service.NoteService;
import com.azure.notes.utils.NoteMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class NoteServiceImpl implements NoteService {

    private final NoteRepository repository;

    public NoteServiceImpl(NoteRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<NoteDto> findAll() {
        return repository.findAll().stream().map(NoteMapper::toDto).collect(Collectors.toList());
    }

    @Override
    public NoteDto findById(Long id) {
        Note note = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Note not found with id: " + id));
        return NoteMapper.toDto(note);
    }

    @Override
    public NoteDto create(NoteDto dto) {
        Note note = NoteMapper.toEntity(dto);
        note = repository.save(note);
        return NoteMapper.toDto(note);
    }

    @Override
    public NoteDto update(Long id, NoteDto dto) {
        Note existing = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Note not found with id: " + id));
        NoteMapper.updateEntityFromDto(dto, existing);
        existing = repository.save(existing);
        return NoteMapper.toDto(existing);
    }

    @Override
    public void delete(Long id) {
        Note existing = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Note not found with id: " + id));
        repository.delete(existing);
    }
}
