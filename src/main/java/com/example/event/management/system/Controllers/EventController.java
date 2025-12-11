package com.example.event.management.system.Controllers;

import com.example.event.management.system.model.Event;
import com.example.event.management.system.services.EventService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class EventController {

    @Autowired
    private EventService service;

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("events", service.getAllEvents());
        return "index";
    }

    @GetMapping("/events")
    public String viewEvents(Model model) {
        model.addAttribute("events", service.getAllEvents());
        return "events";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("event", new Event());
        return "create";
    }

    @PostMapping("/create")
    public String saveEvent(@Valid @ModelAttribute("event") Event event,
                            BindingResult result) {

        if (result.hasErrors()) {
            return "create";
        }

        service.createEvent(event);
        return "redirect:/events";
    }
}
