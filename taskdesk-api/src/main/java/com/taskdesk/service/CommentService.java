package com.taskdesk.service;

import com.taskdesk.api.dto.CommentRequest;
import com.taskdesk.api.dto.CommentResponse;
import com.taskdesk.api.exception.TicketNotFoundException;
import com.taskdesk.api.exception.UserNotFoundException;
import com.taskdesk.model.Comment;
import com.taskdesk.model.Ticket;
import com.taskdesk.model.User;
import com.taskdesk.repository.CommentJpaRepository;
import com.taskdesk.repository.TicketJpaRepository;
import com.taskdesk.repository.UserJpaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CommentService {
    private final CommentJpaRepository commentJpaRepository;
    private final UserJpaRepository userJpaRepository;
    private final TicketJpaRepository ticketJpaRepository;

    public CommentService(CommentJpaRepository commentJpaRepository, UserJpaRepository userJpaRepository, TicketJpaRepository ticketJpaRepository) {
        this.commentJpaRepository = commentJpaRepository;
        this.userJpaRepository = userJpaRepository;
        this.ticketJpaRepository = ticketJpaRepository;
    }
    public List<CommentResponse> getComments(Integer ticketId){
        ticketJpaRepository.findById(ticketId)
                .orElseThrow(()-> new TicketNotFoundException("Ticket not found"));

        return commentJpaRepository.findByTicket_Id(ticketId)
                .stream()
                .map(this::convertToResponse)
                .toList();
    }
    public CommentResponse addComment(
            Integer ticketId,
            CommentRequest request) {

        Ticket ticket = ticketJpaRepository.findById(ticketId)
                .orElseThrow(() ->
                        new TicketNotFoundException("Ticket not found"));

        User author = userJpaRepository.findById(request.authorId())
                .orElseThrow(() ->
                        new UserNotFoundException("Author not found"));

        Comment comment = new Comment(
                ticket,
                author,
                request.body()
        );

        Comment savedComment = commentJpaRepository.save(comment);

        return convertToResponse(savedComment);
    }

    public CommentResponse convertToResponse(Comment comment){
        return new CommentResponse(
                comment.getId(),
                comment.getTicket().getId(),
                comment.getAuthor().getId(),
                comment.getAuthor().getName(),
                comment.getBody(),
                comment.getCreatedAt()
        );
    }
}
