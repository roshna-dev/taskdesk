package com.taskdesk.repository;

import com.taskdesk.model.TicketPriority;
import com.taskdesk.model.TicketStatus;

public interface TicketListProjection {

    Integer getId();

    String getTitle();

    TicketStatus getStatus();

    TicketPriority getPriority();

    String getAssigneeName();
}