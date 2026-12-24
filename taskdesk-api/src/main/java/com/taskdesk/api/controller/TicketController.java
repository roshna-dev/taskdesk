package com.taskdesk.api.controller;

import com.taskdesk.api.dto.TicketRequest;
import com.taskdesk.api.dto.TicketResponse;
import com.taskdesk.model.TicketPriority;
import com.taskdesk.model.TicketStatus;
import com.taskdesk.repository.TicketListProjection;
import com.taskdesk.service.TicketService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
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
    public Page<TicketListProjection> getAllTickets(
            @RequestParam(required = false) TicketStatus status,
            @RequestParam(required = false) TicketPriority priority,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "createdAt,desc") String sort
    ) {
        return ticketService.getTickets(status, priority, page, size, sort);
    }

    @GetMapping("/{id}")
    public TicketResponse getTicketById(@PathVariable Integer id) {
        return ticketService.getTicketById(id);
    }

    @PostMapping
    public TicketResponse createTicket(@Valid @RequestBody TicketRequest request) {
        return ticketService.createTicket(request);
    }
    @PutMapping("/{id}")
    public TicketResponse updateTicket(@PathVariable Integer id, @Valid @RequestBody TicketRequest request) {
        return ticketService.updateTicket(id,request);
    }

    @PatchMapping("/{id}/status")
        public TicketResponse updateTicketStatus(@PathVariable Integer id,@RequestBody Map<String, TicketStatus> request) {
            return ticketService.updateStatus(id, request.get("status"));
    }

    @PatchMapping("/{id}/assignee")
    public TicketResponse updateTicketAssignee(@PathVariable Integer id,@RequestBody Map<String, Integer> request) {
        return ticketService.updateAssignee(id,request.get("assigneeId"));
    }
    @DeleteMapping("/{id}")
    public void deleteTicket(@PathVariable Integer id) {
        ticketService.deleteTicket(id);
    }
    @PatchMapping("/{ticketId}/labels/{labelId}")
    public void addLabel(
            @PathVariable Integer ticketId,
            @PathVariable Integer labelId
    ) {
        ticketService.addLabel(ticketId, labelId);
    }

    @DeleteMapping("/{ticketId}/labels/{labelId}")
    public void removeLabel(
            @PathVariable Integer ticketId,
            @PathVariable Integer labelId
    ) {
        ticketService.removeLabel(ticketId, labelId);
    }
}
