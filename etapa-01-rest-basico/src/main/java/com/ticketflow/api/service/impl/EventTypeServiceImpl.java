package com.ticketflow.api.service.impl;

import com.ticketflow.api.dto.response.EventTypeResponse;
import com.ticketflow.api.service.EventTypeService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EventTypeServiceImpl implements EventTypeService {
    @Override
    public List<EventTypeResponse> findAll() {
        return List.of();
    }
}
