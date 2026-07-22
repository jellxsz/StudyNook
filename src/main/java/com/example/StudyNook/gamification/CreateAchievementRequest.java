package com.example.StudyNook.gamification;

public record CreateAchievementRequest(String name, int thresholdHours, int rewardCoins) {
}
