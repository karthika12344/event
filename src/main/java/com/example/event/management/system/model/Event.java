package com.example.event.management.system.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "event")
public class Event {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Title is required")
    private String title;

    @NotBlank(message = "Description is required")
    private String description;

    @Future(message = "Date must be a future date")
    private LocalDate date;

    @NotBlank(message = "Organizer name is required")
    private String organizer;

    // FIX: Add missing column from database
    @Column(name = "total_seats", nullable = false)
    private int totalSeats;   // Must have value

    @Column(name = "booked_seats", nullable = false)
    private int bookedSeats = 0;  // Default value

    public void setEventDate(LocalDateTime plusDays) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setEventDate'");
    }
}
