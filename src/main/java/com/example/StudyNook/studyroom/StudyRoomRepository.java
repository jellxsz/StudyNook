package com.example.StudyNook.studyroom;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface StudyRoomRepository extends JpaRepository<StudyRoom, UUID> {
    List<StudyRoom> findByHostUserId(UUID hostUserId);
}
