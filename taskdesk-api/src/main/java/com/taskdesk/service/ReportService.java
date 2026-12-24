package com.taskdesk.service;

import com.taskdesk.api.dto.AgentTicketCountResponse;
import com.taskdesk.api.dto.StatusCountResponse;
import com.taskdesk.api.dto.TicketSummaryResponse;
import com.taskdesk.repository.TicketJpaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReportService {

    private final TicketJpaRepository ticketRepository;

    public ReportService(TicketJpaRepository ticketRepository) {
        this.ticketRepository = ticketRepository;
    }

    public TicketSummaryResponse getSummary() {

        List<StatusCountResponse> byStatus =
                ticketRepository.countTicketsByStatus()
                        .stream()
                        .map(result -> new StatusCountResponse(
                                result.getStatus(),
                                result.getCount()
                        ))
                        .toList();

        List<AgentTicketCountResponse> byAgent =
                ticketRepository.countTicketsByAgent()
                        .stream()
                        .map(result -> new AgentTicketCountResponse(
                                result.getAgentId(),
                                result.getAgentName(),
                                result.getTicketCount()
                        ))
                        .toList();

        return new TicketSummaryResponse(byStatus, byAgent);
    }
}