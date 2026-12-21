package com.taskdesk.repository;

import com.taskdesk.model.Comment;
import com.taskdesk.model.Ticket;
import com.taskdesk.model.User;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class InMemoryTicketRepository implements TicketRepository {
    private final List<Ticket> tickets=new ArrayList<Ticket>();

    @Override
    public List<Ticket> findAll(){
        return tickets;
    }

    @Override
    public Optional<Ticket> findById(int id){
        return tickets.stream()
                .filter(ticket -> ticket.getId()==id)
                .findFirst();
    }
    private int nextId =1;
    @Override
    public Ticket save(Ticket ticket){
        ticket.setId(nextId++);
        tickets.add(ticket);
        return ticket;
    }

    @Override
    public void update(Ticket ticket) {
        int index = tickets.indexOf(ticket);
        if(index!=-1){
            tickets.set(index,ticket);
        }
    }

    @Override
    public void delete(int id){
        tickets.removeIf(ticket->ticket.getId()==id);
    }

    @Override
    public Comment saveComment(Comment comment){
        comment.getTicket().getComments().add(comment);
        return comment;
    }

    @Override
    public List<Comment> findCommentsByTicketId(int ticketId) {
        return findById(ticketId)
                .map(Ticket::getComments)
                .orElse(new ArrayList<>());
    }

    @Override
    public void assignAndComment(int ticketId, User assignee, User systemUser) {
        Ticket ticket = findById(ticketId).orElse(null);
        if(ticket == null){
            throw new NullPointerException("Ticket with id "+ticketId+" not found");
        }
        ticket.setAssignee(assignee);

        Comment comment = new Comment(ticket,systemUser,"Ticket assigned to: "+assignee.getName());

        ticket.addComment(comment);
    }
}
