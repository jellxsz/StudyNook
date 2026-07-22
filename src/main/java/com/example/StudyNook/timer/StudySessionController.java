package com.example.StudyNook.timer;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/timer")
public class StudySessionController {

    @Autowired
    private StudySessionService studySessionService;

    @PostMapping("/start")
    public ResponseEntity<StudySession> startSession(@RequestBody StartSessionRequest request){
        StudySession session = studySessionService.startSession(
                request.userId(),
                request.plannedDurationMin(),
                null
        );
        return ResponseEntity.ok(session);
    }

    @PostMapping("/{sessionId}/complete")
    public ResponseEntity<StudySession> completeSession(@PathVariable UUID sessionId){
        StudySession session = studySessionService.completeSession(sessionId);
        return ResponseEntity.ok(session);
    }

    @PostMapping("{sessionId}/cancel")
    public ResponseEntity<StudySession> cancelSession(@PathVariable UUID sessionId){
        StudySession session = studySessionService.cancelSession(sessionId);
        return ResponseEntity.ok(session);
    }

    @GetMapping("/active/{userId}")
    public ResponseEntity<Boolean> isTimerActive(@PathVariable UUID userId){
        boolean active = studySessionService.isTimerActive(userId);
        return ResponseEntity.ok(active);
    }
}
