package com.example.StudyNook.productivity;

import com.example.StudyNook.user.User;
import com.example.StudyNook.user.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Calendar;
import java.util.List;
import java.util.UUID;

@Service
public class CalendarEventService {

    @Autowired
    private CalendarEventRepository calendarEventRepository;

    @Autowired
    private UserRepository userRepository;

    public CalendarEvent createEvent(UUID userId, String title, String description, LocalDate eventDate, LocalTime eventTime){
        User user = userRepository.findById(userId).orElseThrow(() -> new IllegalArgumentException("Korisnik nije pronađen!"));

        CalendarEvent event = new CalendarEvent();
        event.setEventDate(eventDate);
        event.setEventTime(eventTime);
        event.setUser(user);
        event.setDescription(description);
        event.setTitle(title);

        return calendarEventRepository.save(event);
    }

    public void deleteEvent(UUID eventId, UUID currentUserId){
        CalendarEvent event = getEventOrThrow(eventId);

        if(!event.getUser().getId().equals(currentUserId)){
            throw new IllegalStateException("Ne možeš brisati tuđi event!");
        }

        calendarEventRepository.delete(event);
    }

    public List<CalendarEvent> getAllEvents(UUID userId){
        return calendarEventRepository.findByUserIdOrderByEventDateAsc(userId);
    }

    public List<CalendarEvent> getEventsInRange(UUID userId, LocalDate startDate, LocalDate endDate){
        return calendarEventRepository.findByUserIdAndEventDateBetweenOrderByEventDateAsc(userId, startDate, endDate);
    }

    private CalendarEvent getEventOrThrow(UUID eventId){
        return calendarEventRepository.findById(eventId)
                .orElseThrow(() -> new IllegalArgumentException("Event nije pronađen!"));
    }
}
