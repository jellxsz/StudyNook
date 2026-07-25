package com.example.StudyNook.studyroom;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface StudyRoomMemberRepository extends JpaRepository<StudyRoomMember, UUID> {
    List<StudyRoomMember> findByStudyRoomId(UUID studyRoomId);
    Optional<StudyRoomMember> findByStudyRoomIdAndUserId(UUID studyRoomId, UUID userId);
    void deleteByStudyRoomIdAndUserId(UUID studyRoomId, UUID userId);
}
