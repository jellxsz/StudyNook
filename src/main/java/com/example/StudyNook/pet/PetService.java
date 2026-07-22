package com.example.StudyNook.pet;

import com.example.StudyNook.user.User;
import com.example.StudyNook.user.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class PetService {
    private static final int MAX_STAT = 100;
    private static final int FEED_AMOUNT = 30;
    private static final int PLAY_AMOUNT = 20;
    private static final int DECAY_PER_HOUR = 5;

    @Autowired
    private PetRepository petRepository;

    @Autowired
    private UserRepository userRepository;

    public Pet createPet(UUID userId, PetType type, String name){
        User user = userRepository.findById(userId).orElseThrow(() -> new IllegalArgumentException("Korisnik nije pronađen!"));

        petRepository.findByUserId(userId).ifPresent(p -> { throw new IllegalStateException("Korisnik već ima ljubimca!");});

        Pet pet = new Pet();
        pet.setUser(user);
        pet.setType(type);
        pet.setName(name);

        return petRepository.save(pet);
    }

    public Pet feedPet(UUID userId){
        Pet pet = getPetOrThrow(userId);
        pet.setHunger(Math.min(MAX_STAT, pet.getHunger() + FEED_AMOUNT));
        pet.setLastFedAt(LocalDateTime.now());
        return petRepository.save(pet);
    }

    public Pet playWithPet(UUID userId){
        Pet pet = getPetOrThrow(userId);
        pet.setHappiness(Math.min(MAX_STAT, pet.getHappiness() + PLAY_AMOUNT));
        return petRepository.save(pet);
    }

    public Pet getPet(UUID userId){
        return getPetOrThrow(userId);
    }

    public Pet getPetOrThrow(UUID userId){
        return petRepository.findByUserId(userId).orElseThrow(() -> new IllegalArgumentException("Korisnik nema ljubimca!"));
    }

    @Scheduled(cron = "0 0 * * * *")
    public void decayPetStats(){
        List<Pet> allPets = petRepository.findAll();

        for(Pet pet : allPets){
            pet.setHunger(Math.max(0, pet.getHunger() - DECAY_PER_HOUR));
            pet.setHappiness(Math.max(0, pet.getHappiness() - DECAY_PER_HOUR));
            petRepository.save(pet);
        }
    }
}
