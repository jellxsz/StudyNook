package com.example.StudyNook.user;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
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
        return userService.gerUserById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/{id}/streak")
    public ResponseEntity<StreakInfo> getStreak(@PathVariable UUID id){
        User user = userService.gerUserById(id).orElseThrow(() -> new IllegalArgumentException("Korisnik nije pronađen!"));

        int growthStage = streakService.getGrowthStage(user);

        return ResponseEntity.ok(new StreakInfo(user.getCurrentSterak(), user.getPlantType(), growthStage,user.getLastStudyDate()));
    }
}
