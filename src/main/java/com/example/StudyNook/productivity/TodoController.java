package com.example.StudyNook.productivity;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/todos")
public class TodoController {

    @Autowired
    private TodoService todoService;

    @PostMapping
    public ResponseEntity<Todo> createTodo(@RequestBody CreateTodoRequest request, Authentication authentication){
        UUID currentUserId = (UUID) authentication.getPrincipal();
        Todo todo = todoService.createTodo(currentUserId, request.title(), request.dueDate());
        return ResponseEntity.ok(todo);
    }

    @PatchMapping("/{todoId}/toggle")
    public ResponseEntity<Todo> toggleDone(@PathVariable UUID todoId, Authentication authentication){
        UUID currentUserId = (UUID) authentication.getPrincipal();
        Todo todo = todoService.toggleDone(todoId, currentUserId);
        return ResponseEntity.ok(todo);
    }

    @DeleteMapping("/{todoId}")
    public ResponseEntity<Void> deleteTodo(@PathVariable UUID todoId, Authentication authentication){
        UUID currentUserId = (UUID) authentication.getPrincipal();
        todoService.deleteTodo(todoId, currentUserId);
        return ResponseEntity.noContent().build();

    }

    @GetMapping
    public ResponseEntity<List<Todo>> getAllTodos(Authentication authentication){
        UUID currentUserId = (UUID) authentication.getPrincipal();
        return ResponseEntity.ok(todoService.getAllTodos(currentUserId));
    }

    @GetMapping("/pending")
    public ResponseEntity<List<Todo>> getPendingTodos(Authentication authentication){
        UUID currentUserId = (UUID) authentication.getPrincipal();
        return ResponseEntity.ok(todoService.getPendingTodos(currentUserId));
    }

}
