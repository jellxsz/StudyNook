package com.example.StudyNook.timer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import com.example.StudyNook.common.event.StudySessionCompletedEvent;

import com.example.StudyNook.user.User;
import com.example.StudyNook.user.UserRepository;
import com.example.StudyNook.studyroom.StudyRoom;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.UUID;


@Service
public class StudySessionService {

    private static final String ACTIVE_TIMER_PREFIX = "active_timer:";
    private static final int MINUTES_PER_COIN = 20;


    @Autowired
    private org.springframework.context.ApplicationEventPublisher eventPublisher;
    @Autowired
    private StudySessionRepository studySessionRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private RedisTemplate<String, String> redisTemplate;

    public StudySession startSession(UUID userId, int plannedDurationMin, StudyRoom studyRoom){
        User user = userRepository.findById(userId).orElseThrow(()-> new IllegalArgumentException("Korisnik nije pronadjen"));

        if(isTimerActive(userId)){
            throw new IllegalStateException("Korisnik vec ima aktivan tajmer");
        }

        StudySession session = new StudySession();
        session.setUser(user);
        session.setStartedAt(LocalDateTime.now());
        session.setPlannedDurationMin(plannedDurationMin);
        session.setStatus(SessionStatus.ACTIVE);
        session.setStudyRoom(studyRoom);

        StudySession saved = studySessionRepository.save(session);

        redisTemplate.opsForValue().set(
                ACTIVE_TIMER_PREFIX + userId,
                saved.getId().toString(),
                Duration.ofMinutes(plannedDurationMin + 1)
        );

        return saved;
    }

    public StudySession completeSession(UUID sessionId){
        StudySession sessions = studySessionRepository.findById(sessionId).orElseThrow(()->new IllegalArgumentException("Sesija nije pronadjena!"));

        LocalDateTime now = LocalDateTime.now();
        int actualMinutes = (int) ChronoUnit.MINUTES.between(sessions.getStartedAt(), now);

        sessions.setEndedAt(now);
        sessions.setActualDurationMin(actualMinutes);
        sessions.setStatus(SessionStatus.COMPLETED);

        int coinsEarned = actualMinutes/MINUTES_PER_COIN;
        sessions.setCoinsEarned(coinsEarned);

        User user = sessions.getUser();
        user.setCoins(user.getCoins() + coinsEarned);
        userRepository.save(user);

        redisTemplate.delete(ACTIVE_TIMER_PREFIX + user.getId());

        eventPublisher.publishEvent(new StudySessionCompletedEvent(user.getId(), actualMinutes));
        return studySessionRepository.save(sessions);
    }

    public StudySession cancelSession(UUID sessionId){
        StudySession session = studySessionRepository.findById(sessionId).orElseThrow(()->new IllegalArgumentException("Sesija nije pronadjena!"));

        session.setEndedAt(LocalDateTime.now());
        session.setStatus(SessionStatus.CANCELLED);
        session.setCoinsEarned(0);

        redisTemplate.delete(ACTIVE_TIMER_PREFIX + session.getUser().getId());

        return studySessionRepository.save(session);
    }


    public boolean isTimerActive(UUID userId){
        return Boolean.TRUE.equals(redisTemplate.hasKey(ACTIVE_TIMER_PREFIX + userId));
    }
}
