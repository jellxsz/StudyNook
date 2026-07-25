package com.example.StudyNook.feed;

import com.example.StudyNook.common.event.AchievementUnlockedEvent;
import com.example.StudyNook.social.FriendshipService;
import com.example.StudyNook.user.User;
import com.example.StudyNook.user.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class FeedService {

    @Autowired
    private FeedPostRepository feedPostRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private FriendshipService friendshipService;

    @EventListener
    public void onAchievementUnlocked(AchievementUnlockedEvent event){
        User user = userRepository.findById(event.getUserId())
                .orElseThrow(() -> new IllegalArgumentException("Korisnik nije pronađen!"));
        FeedPost post = new FeedPost();
        post.setUser(user);
        post.setContent(user.getUsername() + " je otključao/la postignuće: " + event.getAchievementName() + "! 🎉");

        feedPostRepository.save(post);
    }

    public List<FeedPost> getFeedForUser(UUID userId){
        List<UUID> friendIds = friendshipService.getFriends(userId).stream()
                .map(friendship -> friendship.getRequester().getId().equals(userId)
                ? friendship.getReciever().getId()
                : friendship.getRequester().getId())
                .collect(Collectors.toList());

        if(friendIds.isEmpty()){
            friendIds = List.of(userId);
        }

        return feedPostRepository.findFeedForUser(userId, friendIds);
    }
}
