package com.ticketflow.api.service;

import com.ticketflow.api.dto.response.EventTypeResponse;

import java.util.List;

public interface EventTypeService {
    List<EventTypeResponse> findAll();
}
