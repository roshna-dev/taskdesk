package com.taskdesk.api.controller;

import com.taskdesk.api.dto.TicketRequest;
import com.taskdesk.api.dto.TicketResponse;
import com.taskdesk.service.TicketService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/tickets")
public class TicketController {

    private final TicketService ticketService;  //dependency injection to access service

    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    @GetMapping
    public List<TicketResponse> getAllTickets() {
        return ticketService.getAllTickets();
    }

    @GetMapping("/{id}")
    public TicketResponse getTicketById(@PathVariable Long id) {
        return ticketService.getTicketById(id);
    }

    @PostMapping
    public TicketResponse createTicket(@Valid @RequestBody TicketRequest request) {
        return ticketService.createTicket(request);
    }
    @PutMapping("/{id}")
    public TicketResponse updateTicket(@PathVariable Long id, @Valid @RequestBody TicketRequest request) {
        return ticketService.updateTicket(id,request);
    }

    @PatchMapping("/{id}/status")
        public TicketResponse updateTicketStatus(@PathVariable Long id,@RequestBody Map<String, String> request) {
            return ticketService.updateStatus(id, request.get("status"));
    }

    @PatchMapping("/{id}/assignee")
    public TicketResponse updateTicketAssignee(@PathVariable Long id,@RequestBody Map<String, Integer> request) {
        return ticketService.updateAssignee(id,request.get("assigneeId"));
    }
    @DeleteMapping("/{id}")
    public void deleteTicket(@PathVariable Long id) {
        ticketService.deleteTicket(id);
    }
}
