package com.example.event.management.system.Repository;

import com.example.event.management.system.model.Event;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
public class EventRepositoryTest {

    @Autowired
    private EventRepository eventRepository;

    @Test
    void testSaveEvent() {
        Event event = new Event();
        event.setTitle("Spring Boot Workshop");
        event.setDescription("Learn Spring Boot");
        event.setEventDate(LocalDateTime.now().plusDays(1));

        Event savedEvent = eventRepository.save(event);

        assertThat(savedEvent).isNotNull();
        assertThat(savedEvent.getId()).isNotNull();
        assertThat(savedEvent.getTitle()).isEqualTo("Spring Boot Workshop");
    }

    @Test
    void testFindById() {
        Event event = new Event();
        event.setTitle("Java Meetup");
        event.setDescription("Discuss Java topics");
        event.setEventDate(LocalDateTime.now().plusDays(2));
        Event savedEvent = eventRepository.save(event);

        Optional<Event> foundEvent = eventRepository.findById(savedEvent.getId());
        assertThat(foundEvent).isPresent();
        assertThat(foundEvent.get().getTitle()).isEqualTo("Java Meetup");
    }

    @Test
    void testFindAllEvents() {
        Event event1 = new Event();
        event1.setTitle("Event 1");
        event1.setDescription("Desc 1");
        event1.setEventDate(LocalDateTime.now().plusDays(3));

        Event event2 = new Event();
        event2.setTitle("Event 2");
        event2.setDescription("Desc 2");
        event2.setEventDate(LocalDateTime.now().plusDays(4));

        eventRepository.save(event1);
        eventRepository.save(event2);

        List<Event> events = eventRepository.findAll();
        assertThat(events).hasSize(2);
    }

    @Test
    void testDeleteEvent() {
        Event event = new Event();
        event.setTitle("Delete Me");
        event.setDescription("To be deleted");
        event.setEventDate(LocalDateTime.now().plusDays(5));

        Event savedEvent = eventRepository.save(event);
        eventRepository.deleteById(savedEvent.getId());

        Optional<Event> deletedEvent = eventRepository.findById(savedEvent.getId());
        assertThat(deletedEvent).isNotPresent();
    }
}
