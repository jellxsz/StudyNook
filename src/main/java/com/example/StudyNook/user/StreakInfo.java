package com.example.StudyNook.user;

import com.example.StudyNook.streak.PlantType;

import java.time.LocalDate;

public record StreakInfo(int currentStreak, PlantType plantType, int growthStage, LocalDate lastStudyDay) {
}
