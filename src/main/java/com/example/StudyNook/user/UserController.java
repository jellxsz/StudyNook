package com.example.StudyNook.user;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private com.example.StudyNook.streak.StreakService streakService;

    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody CreateUserRequest request){
        User user = userService.createUser(request.username(), request.email(), request.password());
        return ResponseEntity.ok(user);
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> getUser(@PathVariable UUID id){
        return userService.getUserById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/{id}/streak")
    public ResponseEntity<StreakInfo> getStreak(@PathVariable UUID id){
        User user = userService.getUserById(id).orElseThrow(() -> new IllegalArgumentException("Korisnik nije pronađen!"));

        int growthStage = streakService.getGrowthStage(user);

        return ResponseEntity.ok(new StreakInfo(user.getCurrentSterak(), user.getPlantType(), growthStage,user.getLastStudyDate()));
    }

    @GetMapping("/me")
    public ResponseEntity<User> getCurrentUser(Authentication authentication){
        UUID currentUserId = (UUID) authentication.getPrincipal();
        User user = userService.getUserById(currentUserId)
                .orElseThrow(() -> new IllegalArgumentException("Korisnik nije pronađen!"));

        return ResponseEntity.ok(user);
    }

    @PutMapping("/me")
    public ResponseEntity<User> updateProfil(
            @RequestBody UpdateProfileRequest request,
            Authentication authentication
    ){
        UUID currentUserId = (UUID) authentication.getPrincipal();
        User updated = userService.updateProfile(currentUserId, request.username(), request.email());
        return ResponseEntity.ok(updated);
    }

    @PutMapping("/me/password")
    public ResponseEntity<Void> changePassword(
            @RequestBody ChangePasswordRequest request,
            Authentication authentication
    ){
        UUID currentUserId = (UUID) authentication.getPrincipal();
        userService.changePassword(currentUserId, request.currentPassword(), request.newPassword());
        return ResponseEntity.noContent().build();
    }
}
