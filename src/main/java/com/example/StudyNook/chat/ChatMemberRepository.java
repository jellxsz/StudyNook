package com.example.StudyNook.chat;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ChatMemberRepository extends JpaRepository<ChatMember, UUID> {
    List<ChatMember> findByChatRoomId(UUID chatRoomId);
    List<ChatMember> findByUserId(UUID userId);
}
