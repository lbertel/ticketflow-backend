package com.ticketflow.api.controller;

import com.ticketflow.api.dto.response.EventTypeResponse;
import com.ticketflow.api.service.EventTypeService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/event-types")
public class EventTypeController {

    private final EventTypeService eventTypeService;

    public EventTypeController(EventTypeService eventTypeService) {
        this.eventTypeService = eventTypeService;
    }

    @GetMapping(version = "1.0")
    public List<EventTypeResponse> findAll() {
        return eventTypeService.findAll();
    }
}
