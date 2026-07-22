package com.example.StudyNook.chat;

import java.util.UUID;

public record ChatMessageRequest(UUID chatRoomId, UUID senderId, String content) {
}
