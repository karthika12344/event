package com.example.event.management.system.services;

import com.example.event.management.system.Repository.EventRepository;
import com.example.event.management.system.model.Event;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

class EventServiceImplTest {

    @Mock
    private EventRepository repo;

    @InjectMocks
    private EventServiceImpl eventService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this); // Initialize mocks
    }

    @Test
    void testGetAllEvents() {
        Event event1 = new Event();
        event1.setTitle("Event 1");
        event1.setEventDate(LocalDateTime.now().plusDays(1));

        Event event2 = new Event();
        event2.setTitle("Event 2");
        event2.setEventDate(LocalDateTime.now().plusDays(2));

        when(repo.findAll()).thenReturn(Arrays.asList(event1, event2));

        List<Event> events = eventService.getAllEvents();
        assertThat(events).hasSize(2);
        assertThat(events.get(0).getTitle()).isEqualTo("Event 1");
        assertThat(events.get(1).getTitle()).isEqualTo("Event 2");

        verify(repo, times(1)).findAll();
    }

    @Test
    void testCreateEvent() {
        Event event = new Event();
        event.setTitle("New Event");
        event.setEventDate(LocalDateTime.now().plusDays(3));

        when(repo.save(event)).thenReturn(event);

        Event created = eventService.createEvent(event);
        assertThat(created).isNotNull();
        assertThat(created.getTitle()).isEqualTo("New Event");

        verify(repo, times(1)).save(event);
    }
}
