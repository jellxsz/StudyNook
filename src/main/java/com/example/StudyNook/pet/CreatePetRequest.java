package com.example.StudyNook.pet;

import java.util.UUID;

public record CreatePetRequest(UUID userId, PetType type, String name) {
}
