package com.example.StudyNook.common.event;

import java.util.UUID;

public class StudySessionCompletedEvent {

    private final UUID userId;
    private final int actualDurationMin;

    public StudySessionCompletedEvent(UUID userId, int actualDurationMin){
        this.userId = userId;
        this.actualDurationMin = actualDurationMin;
    }

    public UUID getUserId(){
        return userId;
    }

    public int getActualDurationMin(){
        return actualDurationMin;
    }
}
