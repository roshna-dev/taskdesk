
package com.taskdesk.api.controller;

import com.taskdesk.api.dto.CommentRequest;
import com.taskdesk.api.dto.CommentResponse;
import com.taskdesk.service.CommentService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tickets/{ticketId}/comments")
public class CommentController {

    private final CommentService commentService;

    public CommentController(CommentService commentService) {
        this.commentService = commentService;
    }

    @GetMapping
    public List<CommentResponse> getComments(
            @PathVariable Integer ticketId) {

        return commentService.getComments(ticketId);
    }

    @PostMapping
    public CommentResponse addComment(
            @PathVariable Integer ticketId,
            @Valid @RequestBody CommentRequest request) {

        return commentService.addComment(ticketId, request);
    }
}
