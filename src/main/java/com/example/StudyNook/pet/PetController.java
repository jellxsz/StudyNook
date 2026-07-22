package com.example.StudyNook.pet;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/pets")
public class PetController {

    @Autowired
    private PetService petService;

    @PostMapping
    public ResponseEntity<Pet> createPet(@RequestBody CreatePetRequest request){
        Pet pet = petService.createPet(request.userId(), request.type(), request.name());
        return ResponseEntity.ok(pet);
    }

    @GetMapping("/{userId}")
    public ResponseEntity<Pet> getPet(@PathVariable UUID userId){
        return ResponseEntity.ok(petService.getPet(userId));
    }

    @PostMapping("/{userId}/feed")
    public ResponseEntity<Pet> feedPet(@PathVariable UUID userId){
        return ResponseEntity.ok(petService.feedPet(userId));
    }

    @PostMapping("/{userId}/play")
    public ResponseEntity<Pet> playWithPet(@PathVariable UUID userId){
        return ResponseEntity.ok(petService.playWithPet(userId));
    }
}
