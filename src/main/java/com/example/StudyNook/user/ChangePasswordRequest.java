package com.example.StudyNook.user;

public record ChangePasswordRequest(String currentPassword, String newPassword) {
}
