package com.example.simple.controller;

import com.example.simple.entity.Note;
import com.example.simple.repository.NoteRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/notes")
public class NoteController {
    private final NoteRepository noteRepository;

    public NoteController(NoteRepository noteRepository) {
        this.noteRepository = noteRepository;
    }

    @GetMapping("/{id}")
    public Note getNoteById(@PathVariable int id) {
        return noteRepository.findById(id);
    }

    @PostMapping
    public Note create(@RequestBody Note note) {
        return noteRepository.save(note);
    }
}
