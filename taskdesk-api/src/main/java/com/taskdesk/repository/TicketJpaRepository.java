package com.taskdesk.repository;

import com.taskdesk.model.Ticket;
import com.taskdesk.model.TicketPriority;
import com.taskdesk.model.TicketStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface TicketJpaRepository extends JpaRepository<Ticket, Integer> {
    List<Ticket> findByStatus(TicketStatus status);

    List<Ticket> findByAssignee_IdAndStatus(
            int assigneeId,
            TicketStatus status
    );

    long countByPriority(TicketPriority priority);

    @Query("""
SELECT t FROM Ticket t WHERE LOWER(t.title) LIKE LOWER(CONCAT('%',:keyword,'%')) OR 
LOWER(t.description) LIKE LOWER(CONCAT('%',:keyword,'%'))""")
    List<Ticket> searchByKeyword(@Param("keyword") String keyword);

    @Query("""
    SELECT t.id AS id,
           t.title AS title,
           t.status AS status,
           t.priority AS priority,
           a.name AS assigneeName
    FROM Ticket t
    LEFT JOIN t.assignee a
    WHERE (:status IS NULL OR t.status = :status)
      AND (:priority IS NULL OR t.priority = :priority)
    """)
    Page<TicketListProjection> findTicketsWithFilters(
            @Param("status") TicketStatus status,
            @Param("priority") TicketPriority priority,
            Pageable pageable
    );
    @Query("""
    SELECT t.status AS status,
           COUNT(t) AS count
    FROM Ticket t
    GROUP BY t.status
    """)
    List<StatusCountProjection> countTicketsByStatus();


    @Query("""
    SELECT a.id AS agentId,
           a.name AS agentName,
           COUNT(t) AS ticketCount
    FROM Ticket t
    JOIN t.assignee a
    GROUP BY a.id, a.name
    """)
    List<AgentTicketCountProjection> countTicketsByAgent();

    @Query("""
    SELECT t FROM Ticket t
    LEFT JOIN FETCH t.assignee
    """)
    List<Ticket> findAllWithAssignee();

    @EntityGraph(attributePaths = {"assignee"})
    @Query("SELECT t FROM Ticket t")
    List<Ticket> findAllWithAssigneeUsingEntityGraph();
}
