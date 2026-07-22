package com.example.StudyNook.gamification;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface AchievementUnlockRepository extends JpaRepository<AchievementUnlock, UUID> {
    List<AchievementUnlock> findByUserId(UUID userId);
    boolean existsByUserIdAndAchievementId(UUID userId, UUID achievementId);
}
