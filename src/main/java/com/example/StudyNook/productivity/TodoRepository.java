package com.example.StudyNook.productivity;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface TodoRepository extends JpaRepository<Todo, UUID> {
    List<Todo> findByUserIdOrderByCreatedAtDesc(UUID userId);
    List<Todo> findByUserIdAndDoneOrderByDueDateAsc(UUID userId, Boolean done);
}
