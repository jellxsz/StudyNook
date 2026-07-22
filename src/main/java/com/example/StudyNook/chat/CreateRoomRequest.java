package com.example.StudyNook.chat;

import java.util.List;
import java.util.UUID;

public record CreateRoomRequest(String name, List<UUID> memberIds) {
}
