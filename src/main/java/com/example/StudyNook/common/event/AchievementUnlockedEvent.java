package com.example.StudyNook.common.event;

import lombok.Getter;

import java.util.UUID;

@Getter
public class AchievementUnlockedEvent {

    private final UUID userId;
    private final String achievementName;

    public AchievementUnlockedEvent(UUID userId, String achievementName){
        this.userId = userId;
        this.achievementName = achievementName;
    }
}
