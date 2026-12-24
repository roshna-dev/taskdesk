package com.taskdesk.service;

import com.taskdesk.api.dto.TicketRequest;
import com.taskdesk.api.dto.TicketResponse;
import com.taskdesk.api.exception.TicketNotFoundException;
import com.taskdesk.model.Ticket;
import com.taskdesk.model.TicketPriority;
import com.taskdesk.model.TicketStatus;
import com.taskdesk.model.User;
import com.taskdesk.repository.TicketJpaRepository;
import com.taskdesk.repository.TicketListProjection;
import com.taskdesk.repository.UserJpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import com.taskdesk.model.Label;
import com.taskdesk.repository.LabelJpaRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TicketService {

    private final TicketJpaRepository ticketRepository;
    private final UserJpaRepository userRepository;
    private final LabelJpaRepository labelRepository;

    public TicketService(TicketJpaRepository ticketRepository,
                         UserJpaRepository userRepository,LabelJpaRepository labelRepository) {
        this.ticketRepository = ticketRepository;
        this.userRepository = userRepository;
        this.labelRepository = labelRepository;
    }

    public List<TicketResponse> getAllTickets() {
        return ticketRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    public TicketResponse getTicketById(Integer id) {
        Ticket ticket = ticketRepository.findById(id)
                .orElseThrow(() -> new TicketNotFoundException("Ticket not found"));

        return convertToResponse(ticket);
    }
    @Transactional
    public TicketResponse createTicket(TicketRequest request) {

        User reporter = userRepository.findById(request.reporterId())
                .orElseThrow(() -> new RuntimeException("Reporter not found"));

        User assignee = null;
        if(request.assigneeId() != null) {
            assignee = userRepository.findById(request.assigneeId())
                    .orElseThrow(() -> new RuntimeException("Assignee not found"));
        }

        TicketStatus status = TicketStatus.valueOf(request.status().trim().toUpperCase());
        TicketPriority priority = TicketPriority.valueOf(request.priority().trim().toUpperCase());

        Ticket ticket = new Ticket(
                request.title(),
                request.description(),
                status,
                priority,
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
                ticket.getStatus().name(),
                ticket.getPriority().name(),
                ticket.getReporter().getId(),
                ticket.getAssignee() !=null?ticket.getAssignee().getId():null,
                ticket.getCreatedAt(),
                ticket.getUpdatedAt()
        );
    }
    @Transactional
    public TicketResponse updateTicket(Integer id,TicketRequest request) {
        Ticket ticket = ticketRepository.findById(id)
                .orElseThrow(()-> new TicketNotFoundException("Ticket not found"));

        User reporter = userRepository.findById(request.reporterId())
                .orElseThrow(() -> new RuntimeException("Reporter not found"));

        User assignee = null;
        if(request.assigneeId()!=null){
            assignee= userRepository.findById(request.assigneeId())
                    .orElseThrow(() -> new RuntimeException("Assignee not found"));
        }
        TicketStatus status = TicketStatus.valueOf(request.status().trim().toUpperCase());
        TicketPriority priority = TicketPriority.valueOf(request.priority().trim().toUpperCase());
        ticket.setTitle(request.title());
        ticket.setDescription(request.description());
        ticket.setStatus(status);
        ticket.setPriority(priority);
        ticket.setReporter(reporter);
        ticket.setAssignee(assignee);

        Ticket updatedTicket = ticketRepository.save(ticket);
        return convertToResponse(updatedTicket);

    }
    @Transactional
    public TicketResponse updateStatus(Integer id,TicketStatus newStatus){
        Ticket ticket=ticketRepository.findById(id)
                .orElseThrow(() -> new TicketNotFoundException("Ticket not found"));

        TicketStatus currentStatus = ticket.getStatus();
//        boolean validTransition = (currentStatus.equals("OPEN") && newStatus.equals("IN_PROGRESS") ||
//                currentStatus.equals("IN_PROGRESS")&& newStatus.equals("RESOLVED") ||
//                currentStatus.equals("RESOLVED") && newStatus.equals("CLOSED") ||
//                currentStatus.equals("RESOLVED") && newStatus.equals("OPEN"));
//        if(!validTransition){
//            throw new InvalidStatusTransitionException("Cannot move ticket from "+currentStatus+" to "+newStatus);
//        }
        ticket. changeStatus(newStatus);
        Ticket updatedTicket = ticketRepository.save(ticket);
        return convertToResponse(updatedTicket);
    }
    @Transactional
    public TicketResponse updateAssignee(Integer id,Integer assigneeId){
        Ticket ticket = ticketRepository.findById(id)
                .orElseThrow(() -> new TicketNotFoundException("Ticket not found"));
        User assignee = userRepository.findById(assigneeId)
                .orElseThrow(()-> new RuntimeException("Assignee not found"));
        ticket.setAssignee(assignee);
        Ticket updatedTicket = ticketRepository.save(ticket);
        return convertToResponse(updatedTicket);
    }
    @Transactional
    public void deleteTicket(Integer id) {
        Ticket ticket=ticketRepository.findById(id)
                .orElseThrow(() -> new TicketNotFoundException("Ticket not found"));
        ticketRepository.delete(ticket);
    }
    public Page<TicketListProjection> getTickets(
            TicketStatus status,
            TicketPriority priority,
            int page,
            int size,
            String sort
    ) {
        String[] sortDetails = sort.split(",");

        String sortField = sortDetails[0];

        Sort.Direction direction = sortDetails.length > 1
                ? Sort.Direction.fromString(sortDetails[1])
                : Sort.Direction.ASC;

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by(direction, sortField)
        );

        return ticketRepository.findTicketsWithFilters(
                status,
                priority,
                pageable
        );
    }
    @Transactional
    public void addLabel(Integer ticketId, Integer labelId) {

        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new TicketNotFoundException("Ticket not found"));

        Label label = labelRepository.findById(labelId)
                .orElseThrow(() -> new RuntimeException("Label not found"));

        ticket.addLabel(label);

        ticketRepository.save(ticket);
    }
    @Transactional
    public void removeLabel(Integer ticketId, Integer labelId) {

        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new TicketNotFoundException("Ticket not found"));

        Label label = labelRepository.findById(labelId)
                .orElseThrow(() -> new RuntimeException("Label not found"));

        ticket.removeLabel(label);

        ticketRepository.save(ticket);
    }
}