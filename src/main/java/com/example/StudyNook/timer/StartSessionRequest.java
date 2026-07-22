package com.example.StudyNook.timer;

import java.util.UUID;

public record StartSessionRequest(UUID userId, int plannedDurationMin) {

}

