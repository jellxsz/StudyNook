package com.example.StudyNook.social;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/friends")
public class FriendshipController {

    @Autowired
    private FriendshipService friendshipService;

    @PostMapping("/request/{receiverId}")
    public ResponseEntity<Friendship> sendRequest(
            @PathVariable UUID receiverId,
            Authentication authentication
            ){
        UUID currentUserId = (UUID) authentication.getPrincipal();
        Friendship friendship = friendshipService.sendRequest(currentUserId, receiverId);
        return ResponseEntity.ok(friendship);
    }

    @PostMapping("/{friendshipId}/accept")
    public ResponseEntity<Friendship> acceptRequest(
            @PathVariable UUID friendshipId,
            Authentication authentication
    ){
        UUID currentUserId = (UUID) authentication.getPrincipal();
        Friendship friendship = friendshipService.acceptRequest(friendshipId, currentUserId);
        return ResponseEntity.ok(friendship);
    }

    @DeleteMapping("/{friendshipId}/reject")
    public ResponseEntity<Void> rejectRequest(
            @PathVariable UUID friendshipId,
            Authentication authentication
    ){
        UUID currentUserId = (UUID) authentication.getPrincipal();
        friendshipService.rejectRequest(friendshipId, currentUserId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/pending")
    public ResponseEntity<List<Friendship>> getPendingRequests(Authentication authentication){
        UUID currentUserId = (UUID) authentication.getPrincipal();
        return ResponseEntity.ok(friendshipService.getPendingRequests(currentUserId));
    }

    @GetMapping
    public ResponseEntity<List<Friendship>> getFriends(Authentication authentication){
        UUID currentUserId = (UUID) authentication.getPrincipal();
        return ResponseEntity.ok(friendshipService.getFriends(currentUserId));
    }
}
