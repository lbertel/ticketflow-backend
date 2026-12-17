package com.ticketflow.api.controller;

import com.ticketflow.api.dto.response.EventTypeResponse;
import com.ticketflow.api.service.EventTypeService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.http.MediaType;

import java.util.List;

import static org.mockito.BDDMockito.given;
import static org.mockito.BDDMockito.then;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(EventTypeController.class)
class EventTypeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private EventTypeService service;

    @Test
    @DisplayName("GET /api/event-types with API-Version 1.0 returns 200 and all event types")
    void should_return_all_event_types() throws Exception {
        // arrange
        given(service.findAll()).willReturn(
                List.of(
                        new EventTypeResponse(1L, "Concert", "Live Music performance"),
                        new EventTypeResponse(2L, "Conference", "Talks and workshops")
                )
        );

        // act and assert
        mockMvc.perform(
                        get("/api/event-types")
                                .header("API-Version", "1.0")
                                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].id").value(1L))
                .andExpect(jsonPath("$[0].name").value("Concert"))
                .andExpect(jsonPath("$[0].description").value("Live Music performance"));
    }


    @Test
    @DisplayName("GET /api/event-types with unsupported API-Version 9.9 return 400")
    void should_reject_unsupported_api_version() throws Exception {
        // act and assert
        mockMvc.perform(
                        get("/api/event-types")
                                .header("API-Version", "9.9")
                                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest());

        then(service).shouldHaveNoInteractions();
    }

    @Test
    @DisplayName("GET /api/event-types without API-Version falls back to default 1.0 and returns 200")
    void should_use_default_version_when_header_is_missing() throws Exception {
        // arrange
        given(service.findAll()).willReturn(List.of(
                new EventTypeResponse(1L, "Concert", "Live Music performance"),
                new EventTypeResponse(2L, "Conference", "Talks and workshops")
        ));

        // act and assert
        mockMvc.perform(
                get("/api/event-types")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].id").value(1L))
                .andExpect(jsonPath("$[0].name").value("Concert"))
                .andExpect(jsonPath("$[0].description").value("Live Music performance"));
    }
}
