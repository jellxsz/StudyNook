package com.example.StudyNook.feed;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/feed")
public class FeedController {

    @Autowired
    private FeedService feedService;

    @GetMapping
    public ResponseEntity<List<FeedPost>> getFeed(Authentication authentication){
        UUID currentUserId = (UUID) authentication.getPrincipal();
        return ResponseEntity.ok(feedService.getFeedForUser(currentUserId));
    }
}
