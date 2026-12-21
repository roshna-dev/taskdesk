package com.taskdesk.repository;

import com.taskdesk.model.Comment;
import com.taskdesk.model.Ticket;
import com.taskdesk.model.User;

import java.util.List;
import java.util.Optional;

public interface TicketRepository {
    List<Ticket> findAll();
    Optional<Ticket> findById(int id);
    Ticket save(Ticket ticket);
    void update(Ticket ticket);
    void delete(int id);

    Comment saveComment(Comment comment);
    List<Comment> findCommentsByTicketId(int ticketId);
    void assignAndComment(int ticketId, User assignee, User systemUser);
}