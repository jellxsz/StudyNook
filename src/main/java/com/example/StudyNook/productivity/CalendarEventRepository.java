package com.example.StudyNook.productivity;

import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public interface CalendarEventRepository extends JpaRepository<CalendarEvent, UUID> {
    List<CalendarEvent> findByUserIdOrderByEventDateAsc(UUID userId);
    List<CalendarEvent> findByUserIdAndEventDateBetweenOrderByEventDateAsc(UUID userId,
                                                                           LocalDate startDate,
                                                                           LocalDate endDate);
}
