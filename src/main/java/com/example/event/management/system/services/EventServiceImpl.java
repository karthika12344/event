package com.example.event.management.system.services;


import com.example.event.management.system.model.Event;
import com.example.event.management.system.Repository.EventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EventServiceImpl implements EventService {

    @Autowired
    private EventRepository repo;

    @Override
    public List<Event> getAllEvents() {
        return repo.findAll();
    }

    @Override
    public Event createEvent(Event event) {
        return repo.save(event);
    }
}
