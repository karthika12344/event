package com.example.event.management.system.Controllers;

import com.example.event.management.system.model.Event;
import com.example.event.management.system.services.EventService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;

import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class EventControllerTest {

    @Mock
    private EventService service;

    @Mock
    private Model model;

    @Mock
    private BindingResult result;

    @InjectMocks
    private EventController controller;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    // -----------------------------------
    // 1. GET /
    // -----------------------------------
    @Test
    void testHome() {
        when(service.getAllEvents()).thenReturn(Collections.emptyList());

        String view = controller.home(model);

        verify(model).addAttribute(eq("events"), anyList());
        assertEquals("index", view);
    }

    // -----------------------------------
    // 2. GET /events
    // -----------------------------------
    @Test
    void testViewEvents() {
        when(service.getAllEvents()).thenReturn(Collections.emptyList());

        String view = controller.viewEvents(model);

        verify(model).addAttribute(eq("events"), anyList());
        assertEquals("events", view);
    }

    // -----------------------------------
    // 3. GET /create
    // -----------------------------------
    @Test
    void testCreateForm() {
        String view = controller.createForm(model);

        verify(model).addAttribute(eq("event"), any(Event.class));
        assertEquals("create", view);
    }

    // -----------------------------------
    // 4. POST /create (success)
    // -----------------------------------
    @Test
    void testSaveEventSuccess() {

        Event event = new Event();

        when(result.hasErrors()).thenReturn(false);

        String view = controller.saveEvent(event, result);

        verify(service).createEvent(event);
        assertEquals("redirect:/events", view);
    }

    // -----------------------------------
    // 5. POST /create (validation error)
    // -----------------------------------
    @Test
    void testSaveEventValidationError() {

        Event event = new Event();

        when(result.hasErrors()).thenReturn(true);

        String view = controller.saveEvent(event, result);

        verify(service, never()).createEvent(any());
        assertEquals("create", view);
    }
}
