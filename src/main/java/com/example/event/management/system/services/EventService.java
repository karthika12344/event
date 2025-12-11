package com.example.event.management.system.services;

import com.example.event.management.system.model.Event;
import java.util.List;

public interface EventService {
    List<Event> getAllEvents();
    Event createEvent(Event event);
}
