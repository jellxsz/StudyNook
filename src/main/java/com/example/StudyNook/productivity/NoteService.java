package com.example.StudyNook.productivity;

import com.example.StudyNook.user.User;
import com.example.StudyNook.user.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class NoteService {

    @Autowired
    private NoteRepository noteRepository;

    @Autowired
    private UserRepository userRepository;

    public Note createdNote(UUID userId, String content){
        User user = userRepository.findById(userId).orElseThrow(() -> new IllegalArgumentException("Korisnik nije pronađen!"));

        Note note = new Note();
        note.setUser(user);
        note.setContent(content);

        return noteRepository.save(note);
    }

    public Note updateNote(UUID noteId, UUID currentUserId, String newContent){
        Note note = getNoteOrThrow(noteId);

        if(!note.getUser().getId().equals(currentUserId)){
            throw new IllegalStateException("Ne možeš menjati tuđu belešku!");
        }

        note.setContent(newContent);
        note.setUpdatetAt(LocalDateTime.now());

        return noteRepository.save(note);
    }

    public void deleteNote(UUID noteId, UUID currentUserId){
        Note note = getNoteOrThrow(noteId);

        if(!note.getUser().getId().equals(currentUserId)){
            throw new IllegalStateException("Ne možeš brisati tuđu belešku!");
        }

        noteRepository.delete(note);
    }

    public List<Note> getAllNotes(UUID userId){
        return noteRepository.findByUserIdOrderByCreatedAtDesc(userId);
    }

    public Note getNoteOrThrow(UUID noteId){
        return noteRepository.findById(noteId).orElseThrow(() -> new IllegalArgumentException("Beleška nije pronađena!"));
    }
}
