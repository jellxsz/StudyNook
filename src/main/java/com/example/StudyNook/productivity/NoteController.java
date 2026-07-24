package com.example.StudyNook.productivity;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/notes")
public class NoteController {

    @Autowired
    private NoteService noteService;

    @PostMapping
    public ResponseEntity<Note> createNote(@RequestBody NoteRequest request, Authentication authentication){
        UUID currentUserId = (UUID) authentication.getPrincipal();
        Note note = noteService.createdNote(currentUserId, request.content());
        return ResponseEntity.ok(note);
    }

    @PutMapping("/{noteId}")
    public ResponseEntity<Note> updateNote(@PathVariable UUID noteId, @RequestBody NoteRequest request, Authentication authentication){
        UUID currentUserId = (UUID) authentication.getPrincipal();
        Note note = noteService.updateNote(noteId, currentUserId, request.content());
        return ResponseEntity.ok(note);
    }

    @DeleteMapping("/{noteId}")
    public ResponseEntity<Void> deleteNote(@PathVariable UUID noteId, Authentication authentication){
        UUID currentUserId = (UUID) authentication.getPrincipal();
        noteService.deleteNote(noteId, currentUserId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<Note>> getAllNotes(Authentication authentication){
        UUID currentUserId = (UUID) authentication.getPrincipal();
        return ResponseEntity.ok(noteService.getAllNotes(currentUserId));
    }
}
