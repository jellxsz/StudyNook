package com.example.StudyNook.common.auth;

import com.example.StudyNook.common.security.JwtUtil;
import com.example.StudyNook.user.User;
import com.example.StudyNook.user.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request){
        User user = userRepository.findByEmail(request.email()).orElse(null);

        if(user == null || !passwordEncoder.matches(
                request.password(), user.getPasswordHash()
        )){
            return ResponseEntity.status(401).body("Pogrešan email ili lozinka");
        }

        String token = jwtUtil.generateToken(user.getId(),user.getEmail());

        return ResponseEntity.ok(new LoginResponse(token, user.getId(), user.getUsername()));
    }
}
