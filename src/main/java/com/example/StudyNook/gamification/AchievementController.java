package com.example.StudyNook.gamification;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/achievements")
public class AchievementController {

    @Autowired
    private AchievementRepository achievementRepository;

    @PostMapping
    public ResponseEntity<Achievement> createAchievement(@RequestBody CreateAchievementRequest request){
        Achievement achievement = new Achievement();
        achievement.setName(request.name());
        achievement.setRewardCoins(request.rewardCoins());
        achievement.setThresholdHours(request.thresholdHours());

        Achievement saved = achievementRepository.save(achievement);
        return ResponseEntity.ok(saved);
    }

    @GetMapping
    public ResponseEntity<List<Achievement>> getAllAchievements(){
        return ResponseEntity.ok(achievementRepository.findAll());
    }


}
