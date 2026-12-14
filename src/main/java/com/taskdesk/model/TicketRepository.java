package com.taskdesk.model;
import java.util.*;
public interface TicketRepository {
    List<Ticket> findAll();
    Optional<Ticket> findById(int id);
    Ticket save(Ticket ticket);
    void update(Ticket ticket);
    void delete(int id);

    Comment saveComment(Comment comment);
    List<Comment> findCommentsByTicketId(int ticketId);
    void assignAndComment(int ticketId,User assignee,User systemUser);
}