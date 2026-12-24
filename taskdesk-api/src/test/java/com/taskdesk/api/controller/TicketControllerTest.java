package com.taskdesk.api.controller;

import com.taskdesk.api.dto.TicketResponse;
import com.taskdesk.api.exception.GlobalExceptionHandler;
import com.taskdesk.api.exception.TicketNotFoundException;
import com.taskdesk.api.exception.InvalidStatusTransitionException;
import com.taskdesk.model.TicketStatus;
import com.taskdesk.service.TicketService;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(TicketController.class)
@Import(GlobalExceptionHandler.class)
class TicketControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private TicketService ticketService;

    // 1. GET ticket successfully
    @Test
    void shouldGetTicketSuccessfully() throws Exception {

        TicketResponse response = new TicketResponse(
                1,
                "Login issue",
                "Cannot log in",
                "OPEN",
                "HIGH",
                1,
                null,
                null,
                null
        );

        when(ticketService.getTicketById(1))
                .thenReturn(response);

        mockMvc.perform(get("/api/tickets/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.title").value("Login issue"));
    }

    // 2. POST ticket successfully
    @Test
    void shouldCreateTicketSuccessfully() throws Exception {

        TicketResponse response = new TicketResponse(
                1,
                "Login issue",
                "Cannot log in",
                "OPEN",
                "HIGH",
                1,
                null,
                null,
                null
        );

        when(ticketService.createTicket(
                org.mockito.ArgumentMatchers.any()
        )).thenReturn(response);

        mockMvc.perform(post("/api/tickets")
                        .contentType("application/json")
                        .content("""
                                {
                                    "title": "Login issue",
                                    "description": "Cannot log in",
                                    "status": "OPEN",
                                    "priority": "HIGH",
                                    "reporterId": 1,
                                    "assigneeId": null
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.title").value("Login issue"));
    }

    // 3. Invalid request - 400
    @Test
    void shouldReturn400ForInvalidRequest() throws Exception {

        mockMvc.perform(post("/api/tickets")
                        .contentType("application/json")
                        .content("""
                                {
                                    "title": "",
                                    "description": "Cannot log in",
                                    "status": "OPEN",
                                    "priority": "HIGH",
                                    "reporterId": 1
                                }
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.message")
                        .value("Validation Failed"))
                .andExpect(jsonPath("$.fieldErrors.title").exists());
    }

    // 4. Ticket not found - 404
    @Test
    void shouldReturn404WhenTicketDoesNotExist() throws Exception {

        when(ticketService.getTicketById(99))
                .thenThrow(new TicketNotFoundException("Ticket not found"));

        mockMvc.perform(get("/api/tickets/99"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.message")
                        .value("Ticket not found"));
    }

    // 5. Invalid status transition - 409
    @Test
    void shouldReturn409ForInvalidStatusTransition() throws Exception {

        when(ticketService.updateStatus(1, TicketStatus.CLOSED))
                .thenThrow(new InvalidStatusTransitionException(
                        "Invalid status transition"
                ));

        mockMvc.perform(patch("/api/tickets/1/status")
                        .contentType("application/json")
                        .content("""
                                {
                                    "status": "CLOSED"
                                }
                                """))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.status").value(409))
                .andExpect(jsonPath("$.message")
                        .value("Invalid status transition"));
    }
}