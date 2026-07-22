package com.example.StudyNook.productivity;

import java.time.LocalDate;

public record CreateTodoRequest(String title, LocalDate dueDate) {
}
