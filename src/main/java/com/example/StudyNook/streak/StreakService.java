package com.example.StudyNook.streak;

import com.example.StudyNook.common.event.StudySessionCompletedEvent;
import com.example.StudyNook.user.User;
import com.example.StudyNook.user.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class StreakService {

    @Autowired
    private UserRepository userRepository;

    @EventListener
    public void onStudySessionCompleted(StudySessionCompletedEvent event){
        updateSterak(event.getUserId());
    }

    public void updateSterak(UUID userId){
        User user = userRepository.findById(userId).orElseThrow(() -> new IllegalArgumentException("Korisnik nije pronađen!"));

        LocalDate today = LocalDate.now();
        LocalDate lastStudy = user.getLastStudyDate();

        if(lastStudy != null && lastStudy.equals(today)){
            return;
        }

        if(lastStudy != null && lastStudy.equals(today.minusDays(1))){
            user.setCurrentSterak(user.getCurrentSterak() + 1);
        }else {
            user.setCurrentSterak(1);
        }

        user.setLastStudyDate(today);
        userRepository.save(user);
    }

    public int getGrowthStage(User user){
        int streak = user.getCurrentSterak();
        if(streak >= 30) return 4;
        if(streak >= 14) return 3;
        if(streak >= 7) return 2;
        if(streak >= 1) return 1;
        return 0;
    }

    @Scheduled(cron = "0 0 0 * * *")
    public void resetBrokenStreaks(){
        LocalDate yesterday = LocalDate.now().minusDays(1);
        List<User> allusers = userRepository.findAll();

        for(User user : allusers){
            LocalDate lastStudy = user.getLastStudyDate();
            if(lastStudy != null && lastStudy.isBefore(yesterday)){
                user.setCurrentSterak(0);
                userRepository.save(user);
            }
        }
    }
}
