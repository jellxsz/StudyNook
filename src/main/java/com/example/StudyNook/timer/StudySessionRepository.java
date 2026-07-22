package com.example.StudyNook.timer;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface StudySessionRepository extends JpaRepository<StudySession, UUID> {
    List<StudySession> findByUserIdOrderByStartedAtDesc(UUID userId);
    List<StudySession> findByUserIdAndStatus(UUID userId, SessionStatus status);
}
