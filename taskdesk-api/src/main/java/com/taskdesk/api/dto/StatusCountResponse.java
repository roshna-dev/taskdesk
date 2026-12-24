package com.taskdesk.api.dto;

import com.taskdesk.model.TicketStatus;

public record StatusCountResponse(
        TicketStatus status,
        Long count
) {}