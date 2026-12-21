package com.taskdesk.api.dto;
import java.util.Date;

public record CommentResponse(
        Integer id,
        Integer ticketId,
        Integer authorId,
        String authorName,
        String body,
        Date createdAt
        ){}
