package com.taskdesk.repository;

import com.taskdesk.model.TicketStatus;

public interface StatusCountProjection {

    TicketStatus getStatus();

    Long getCount();
}