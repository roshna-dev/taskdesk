package com.taskdesk.api.dto;

import java.util.List;

public record TicketSummaryResponse(
        List<StatusCountResponse> byStatus,
        List<AgentTicketCountResponse> byAgent
) {}
