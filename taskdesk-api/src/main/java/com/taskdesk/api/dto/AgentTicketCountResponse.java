package com.taskdesk.api.dto;

public record AgentTicketCountResponse(
        Integer agentId,
        String agentName,
        Long ticketCount
) {}