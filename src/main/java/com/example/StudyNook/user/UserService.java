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

    public Optional<User> gerUserById(UUID id){
        return userRepository.findById(id);
    }

    public Optional<User> getUserByEmail(String email) {return userRepository.findByEmail(email); }

}
