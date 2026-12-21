package com.taskdesk.api.dto;

import java.util.Date;

public record TicketResponse(
        int id,
        String title,
        String description,
        String status,
        String priority,
        Integer reporterId,
        Integer assigneeId,
        Date createdAt,
        Date updatedAt
) {}
