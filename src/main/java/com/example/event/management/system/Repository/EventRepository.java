package com.example.event.management.system.Repository;

import com.example.event.management.system.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventRepository extends JpaRepository<Event, Long> {}
