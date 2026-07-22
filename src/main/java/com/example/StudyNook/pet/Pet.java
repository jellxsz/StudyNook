package com.example.StudyNook.pet;

import com.example.StudyNook.user.User;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "pets")
@Getter
@Setter
public class Pet {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PetType type;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private Integer hunger = 100;

    @Column(nullable = false)
    private Integer happiness = 100;

    @Column(nullable = false)
    private LocalDateTime lastFedAt = LocalDateTime.now();
}
