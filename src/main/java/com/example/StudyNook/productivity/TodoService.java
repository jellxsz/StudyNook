package com.example.StudyNook.productivity;

import com.example.StudyNook.user.User;
import com.example.StudyNook.user.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
public class TodoService {

    @Autowired
    private TodoRepository todoRepository;

    @Autowired
    private UserRepository userRepository;

    public Todo createTodo(UUID userId, String title, LocalDate dueDate){
        User user = userRepository.findById(userId).orElseThrow(() -> new IllegalArgumentException("Korisnik nije pronađen!"));

        Todo todo = new Todo();
        todo.setUser(user);
        todo.setTitle(title);
        todo.setDueDate(dueDate);

        return todoRepository.save(todo);
    }

    public Todo toggleDone(UUID todoId, UUID currentUserId){
        Todo todo = getTodoOrThrow(todoId);

        if(!todo.getUser().getId().equals(currentUserId)){
            throw new IllegalStateException("Ne možeš menjati tuđu to-do stavku!");
        }

        todo.setDone(!todo.getDone());
        return todoRepository.save(todo);
    }

    public void deleteTodo(UUID todoId, UUID currentUserId){
        Todo todo = getTodoOrThrow(todoId);

        if(!todo.getUser().getId().equals(currentUserId)){
            throw new IllegalStateException("Ne možeš brisati tuđu to-do stavku!");
        }

        todoRepository.delete(todo);
    }

    public List<Todo> getAllTodos(UUID userId){
        return todoRepository.findByUserIdOrderByCreatedAtDesc(userId);
    }

    public List<Todo> getPendingTodos(UUID userId){
        return todoRepository.findByUserIdAndDoneOrderByDueDateAsc(userId, false);
    }

    private Todo getTodoOrThrow(UUID todoId){
        return todoRepository.findById(todoId).orElseThrow(() -> new IllegalArgumentException("To-do sstavka nije pronađena!"));
    }
}
