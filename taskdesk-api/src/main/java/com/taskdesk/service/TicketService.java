package com.taskdesk.service;

import com.taskdesk.api.dto.TicketRequest;
import com.taskdesk.api.dto.TicketResponse;
import com.taskdesk.api.exception.InvalidStatusTransitionException;
import com.taskdesk.api.exception.TicketNotFoundException;
import com.taskdesk.model.Ticket;
import com.taskdesk.model.User;
import com.taskdesk.repository.TicketJpaRepository;
import com.taskdesk.repository.UserJpaRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Service
public class TicketService {

    private final TicketJpaRepository ticketRepository;
    private final UserJpaRepository userRepository;

    public TicketService(TicketJpaRepository ticketRepository,
                         UserJpaRepository userRepository) {
        this.ticketRepository = ticketRepository;
        this.userRepository = userRepository;
    }

    public List<TicketResponse> getAllTickets() {
        return ticketRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    public TicketResponse getTicketById(Long id) {
        Ticket ticket = ticketRepository.findById(id)
                .orElseThrow(() -> new TicketNotFoundException("Ticket not found"));

        return convertToResponse(ticket);
    }

    public TicketResponse createTicket(TicketRequest request) {

        User reporter = userRepository.findById(request.reporterId())
                .orElseThrow(() -> new RuntimeException("Reporter not found"));

        User assignee = null;
        if(request.assigneeId() != null) {
            assignee = userRepository.findById(request.assigneeId())
                    .orElseThrow(() -> new RuntimeException("Assignee not found"));
        }
        Ticket ticket = new Ticket(
                request.title(),
                request.description(),
                request.status(),
                request.priority(),
                reporter,
                assignee
        );

        Ticket savedTicket = ticketRepository.save(ticket);

        return convertToResponse(savedTicket);
    }

    private TicketResponse convertToResponse(Ticket ticket) {
        return new TicketResponse(
                ticket.getId(),
                ticket.getTitle(),
                ticket.getDescription(),
                ticket.getStatus(),
                ticket.getPriority(),
                ticket.getReporter().getId(),
                ticket.getAssignee() !=null?ticket.getAssignee().getId():null,
                ticket.getCreatedAt(),
                ticket.getUpdatedAt()
        );
    }
    public TicketResponse updateTicket(Long id,TicketRequest request) {
        Ticket ticket = ticketRepository.findById(id)
                .orElseThrow(()-> new TicketNotFoundException("Ticket not found"));

        User reporter = userRepository.findById(request.reporterId())
                .orElseThrow(() -> new RuntimeException("Reporter not found"));

        User assignee = null;
        if(request.assigneeId()!=null){
            assignee= userRepository.findById(request.assigneeId())
                    .orElseThrow(() -> new RuntimeException("Assignee not found"));
        }
        ticket.setTitle(request.title());
        ticket.setDescription(request.description());
        ticket.setStatus(request.status());
        ticket.setPriority(request.priority());
        ticket.setReporter(reporter);
        ticket.setAssignee(assignee);

        Ticket updatedTicket = ticketRepository.save(ticket);
        return convertToResponse(updatedTicket);

    }
    public TicketResponse updateStatus(Long id,String newStatus){
        Ticket ticket=ticketRepository.findById(id)
                .orElseThrow(() -> new TicketNotFoundException("Ticket not found"));
        String currentStatus = ticket.getStatus();
        boolean validTransition = (currentStatus.equals("OPEN") && newStatus.equals("IN_PROGRESS") ||
                currentStatus.equals("IN_PROGRESS")&& newStatus.equals("RESOLVED") ||
                currentStatus.equals("RESOLVED") && newStatus.equals("CLOSED") ||
                currentStatus.equals("RESOLVED") && newStatus.equals("OPEN"));
        if(!validTransition){
            throw new InvalidStatusTransitionException("Cannot move ticket from "+currentStatus+" to "+newStatus);
        }
        ticket.setStatus(newStatus);
        Ticket updatedTicket = ticketRepository.save(ticket);
        return convertToResponse(updatedTicket);
    }

    public TicketResponse updateAssignee(Long id,Integer assigneeId){
        Ticket ticket = ticketRepository.findById(id)
                .orElseThrow(() -> new TicketNotFoundException("Ticket not found"));
        User assignee = userRepository.findById(assigneeId)
                .orElseThrow(()-> new RuntimeException("Assignee not found"));
        ticket.setAssignee(assignee);
        Ticket updatedTicket = ticketRepository.save(ticket);
        return convertToResponse(updatedTicket);
    }

    public void deleteTicket(Long id) {
        Ticket ticket=ticketRepository.findById(id)
                .orElseThrow(() -> new TicketNotFoundException("Ticket not found"));
        ticketRepository.delete(ticket);
    }
}