package com.example.StudyNook.common.auth;

import java.util.UUID;

public record LoginResponse(String token, UUID userId, String username) {
}
