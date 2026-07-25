package com.example.StudyNook.gamification;

import com.example.StudyNook.common.event.AchievementUnlockedEvent;
import com.example.StudyNook.common.event.StudySessionCompletedEvent;
import com.example.StudyNook.common.event.AchievementUnlockedEvent;
import com.example.StudyNook.user.User;
import com.example.StudyNook.user.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class GamificationService {

    private static final int XP_PER_MINUTE = 1;
    private static final int XP_PER_LEVEL = 100;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private AchievementRepository achievementRepository;

    @Autowired
    private AchievementUnlockRepository achievementUnlockRepository;

    @Autowired
    private org.springframework.context.ApplicationEventPublisher eventPublisher;

    public void addStudyProgress(UUID userId, int minutesStudied){
        User user = userRepository.findById(userId).orElseThrow(() -> new IllegalArgumentException("Korisnik nije pronađen!"));

        user.setTotalStudyMinutes(user.getTotalStudyMinutes() + minutesStudied);

        int xpGained = minutesStudied * XP_PER_MINUTE;
        user.setXp(user.getXp() + xpGained);

        while(user.getXp() >= XP_PER_LEVEL){ //mozda napravi da za svaki naredni level treba vise xp a ne da je za svaki 100
            user.setXp(user.getXp() - XP_PER_LEVEL);
            user.setLevel(user.getLevel() + 1);
        }

        userRepository.save(user);

        checkAchievements(user);

    }

    private void checkAchievements(User user){
        int totalHours = user.getTotalStudyMinutes() / 60;

        List<Achievement> achievements = achievementRepository.findAll();

        for(Achievement achievement : achievements){
            if(totalHours >= achievement.getThresholdHours()){
                boolean alreadyUnlocked = achievementUnlockRepository.existsByUserIdAndAchievementId(user.getId(), achievement.getId());

                if(!alreadyUnlocked){
                    AchievementUnlock unlock = new AchievementUnlock();
                    unlock.setUser(user);
                    unlock.setAchievement(achievement);
                    achievementUnlockRepository.save(unlock);

                    user.setCoins(user.getCoins() + achievement.getRewardCoins());
                    userRepository.save(user);

                    eventPublisher.publishEvent(new AchievementUnlockedEvent(user.getId(), achievement.getName()));
                }
            }
        }
    }

    @EventListener
    public void onStudySessionCompleted(StudySessionCompletedEvent event){
            addStudyProgress(event.getUserId(), event.getActualDurationMin());
    }
}
