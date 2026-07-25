package com.example.StudyNook.user;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;
import java.util.UUID;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public User createUser(String username, String email, String password){
        userRepository.findByEmail(email).ifPresent(u -> {
            throw new IllegalStateException("Email je vec zauzet!");
        });

        userRepository.findByUsername(username).ifPresent(u -> {
            throw new IllegalStateException("Korisnicko ime je vec zauzeto!");
        });

        User user = new User();
        user.setUsername(username);
        user.setEmail(email);
        user.setPasswordHash(passwordEncoder.encode(password));

        return userRepository.save(user);
    }

    public Optional<User> getUserById(UUID id){
        return userRepository.findById(id);
    }

    public Optional<User> getUserByEmail(String email) {return userRepository.findByEmail(email); }

    public User updateProfile(UUID userId, String newUsername, String newEmail){
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("Korisnik nije pronađen!"));

        if(!user.getUsername().equals(newUsername)){
            userRepository.findByUsername(newUsername).ifPresent(existing -> {
                throw new IllegalStateException("Korisničko ime je već zauzeto!");
            });
            user.setUsername(newUsername);
        }

        if(!user.getEmail().equals(newEmail)){
            userRepository.findByEmail(newEmail).ifPresent(existing -> {
                throw new IllegalStateException("Email je već zauzeto!");
            });
            user.setEmail(newEmail);
        }

        return userRepository.save(user);
    }

    public void changePassword(UUID userId, String currentPassword, String newPassword){
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("Korisnik nije pronađen!"));

        if(!passwordEncoder.matches(currentPassword, user.getPasswordHash())){
            throw new IllegalStateException("Trenutna lozinka nije tačna");
        }

        user.setPasswordHash(passwordEncoder.encode(newPassword));
        userRepository.save(user);
    }

}
