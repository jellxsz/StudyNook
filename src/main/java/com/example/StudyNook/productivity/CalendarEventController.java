package com.example.StudyNook.productivity;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/calendar")
public class CalendarEventController {

    @Autowired
    private CalendarEventService calendarEventService;

    @PostMapping
    public ResponseEntity<CalendarEvent> createEvent(
            @RequestBody CalendarEventRequest request,
            Authentication authentication
    ){
        UUID currentUserId = (UUID) authentication.getPrincipal();
        CalendarEvent event = calendarEventService.createEvent(currentUserId, request.title(), request.description(), request.eventDate(), request.eventTime());
        return ResponseEntity.ok(event);
    }

    @DeleteMapping("/{eventId}")
    public ResponseEntity<Void> deleteEvent(@PathVariable UUID eventId, Authentication authentication){
        UUID currentUserId = (UUID) authentication.getPrincipal();
        calendarEventService.deleteEvent(eventId, currentUserId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<CalendarEvent>> getAllEvents(Authentication authentication){
        UUID currentUserId = (UUID) authentication.getPrincipal();
        return ResponseEntity.ok(calendarEventService.getAllEvents(currentUserId));
    }

    @GetMapping("/range")
    public ResponseEntity<List<CalendarEvent>> getEventsInRange(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)LocalDate start,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)LocalDate end,
            Authentication authentication
            ){
        UUID currentUserId = (UUID) authentication.getPrincipal();
        return ResponseEntity.ok(calendarEventService.getEventsInRange(currentUserId, start ,end));
    }
}
