package com.example.StudyNook.productivity;

import java.time.LocalDate;
import java.time.LocalTime;

public record CalendarEventRequest(String title, String description, LocalDate eventDate, LocalTime eventTime) {
}
