package com.taskdesk.api.dto;

import com.taskdesk.api.validation.ValidUrgentDescription;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@ValidUrgentDescription
public record TicketRequest(
        @NotBlank(message = "Title is required")
        String title,
        @NotBlank(message ="Description is required")
        String description,
        @NotBlank(message = "Status is required")
        String status,
        @NotBlank(message = "Priority is required")
        String priority,
        @NotNull(message = "Reported Id is required")
        Integer reporterId,
        Integer assigneeId
) {}
