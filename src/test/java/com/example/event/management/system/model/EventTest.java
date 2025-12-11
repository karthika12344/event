package com.example.event.management.system.model;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

public class EventTest {

    private Validator validator;

    @BeforeEach
    void setup() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @Test
    void testValidEvent() {
        Event event = new Event();
        event.setTitle("Tech Conference");
        event.setDescription("Latest tech event");
        event.setDate(LocalDate.now().plusDays(5));
        event.setOrganizer("John Doe");
        event.setTotalSeats(100);

        Set<ConstraintViolation<Event>> violations = validator.validate(event);

        // Should NOT contain validation errors
        assertThat(violations).isEmpty();
    }

    @Test
    void testInvalidEvent_missingFields() {
        Event event = new Event(); // Missing all required fields

        Set<ConstraintViolation<Event>> violations = validator.validate(event);

        // Must have validation errors
        assertThat(violations).isNotEmpty();
    }

    @Test
    void testInvalidPastDate() {
        Event event = new Event();
        event.setTitle("Test");
        event.setDescription("Test Desc");
        event.setOrganizer("Test Org");
        event.setTotalSeats(50);
        event.setDate(LocalDate.now().minusDays(1)); // ❌ past date

        Set<ConstraintViolation<Event>> violations = validator.validate(event);

        // Should show error because date must be in future
        assertThat(violations).isNotEmpty();
    }

    @Test
    void testBookedSeatsDefaultValue() {
        Event event = new Event();

        // default value is 0
        assertThat(event.getBookedSeats()).isEqualTo(0);
    }
}
