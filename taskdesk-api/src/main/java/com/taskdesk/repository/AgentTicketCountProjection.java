package com.taskdesk.repository;

public interface AgentTicketCountProjection {

    Integer getAgentId();

    String getAgentName();

    Long getTicketCount();
}