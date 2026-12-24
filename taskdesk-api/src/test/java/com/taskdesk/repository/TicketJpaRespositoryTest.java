
package com.taskdesk.repository;
import com.taskdesk.TaskdeskApiApplication;
import com.taskdesk.model.Ticket;
import com.taskdesk.model.TicketPriority;
import com.taskdesk.model.TicketStatus;
import com.taskdesk.model.User;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityManager;
import org.hibernate.SessionFactory;
import org.hibernate.stat.Statistics;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.TransactionDefinition;
import org.springframework.transaction.support.TransactionTemplate;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import org.springframework.test.context.ContextConfiguration;

@ContextConfiguration(classes = TaskdeskApiApplication.class)
@DataJpaTest
class TicketJpaRepositoryTest {

    @Autowired
    private TicketJpaRepository ticketRepository;

    @Autowired
    private UserJpaRepository userRepository;

    @Autowired
    EntityManagerFactory entityManagerFactory;

    @Autowired
    private EntityManager entityManager;

    @Autowired
    private PlatformTransactionManager transactionManager;

    @Test
    void shouldFindTicketsByStatus() {
        User reporter = userRepository.save(
                new User(0, "Rosh", "rosh@test.com", "CUSTOMER")
        );

        Ticket ticket = new Ticket(
                "Login issue",
                "Cannot log in",
                TicketStatus.OPEN,
                TicketPriority.HIGH,
                reporter,
                null
        );

        ticketRepository.save(ticket);

        List<Ticket> results =
                ticketRepository.findByStatus(TicketStatus.OPEN);

        assertThat(results).isNotEmpty();
        assertThat(results).allMatch(
                t -> t.getStatus() == TicketStatus.OPEN
        );
    }

    @Test
    void shouldFindTicketsByAssigneeAndStatus() {
        User reporter = userRepository.save(
                new User(0, "Rosh", "rosh2@test.com", "CUSTOMER")
        );

        User assignee = userRepository.save(
                new User(0, "Agent", "agent@test.com", "AGENT")
        );

        Ticket ticket = new Ticket(
                "Payment issue",
                "Payment failed",
                TicketStatus.IN_PROGRESS,
                TicketPriority.HIGH,
                reporter,
                assignee
        );

        ticketRepository.save(ticket);

        List<Ticket> results =
                ticketRepository.findByAssignee_IdAndStatus(
                        assignee.getId(),
                        TicketStatus.IN_PROGRESS
                );

        assertThat(results).hasSize(1);
    }

    @Test
    void shouldCountTicketsByPriority() {
        User reporter = userRepository.save(
                new User(0, "Rosh", "rosh3@test.com", "CUSTOMER")
        );

        ticketRepository.save(new Ticket(
                "Bug one", "Description one",
                TicketStatus.OPEN, TicketPriority.HIGH,
                reporter, null
        ));

        ticketRepository.save(new Ticket(
                "Bug two", "Description two",
                TicketStatus.OPEN, TicketPriority.HIGH,
                reporter, null
        ));

        long count = ticketRepository.countByPriority(
                TicketPriority.HIGH
        );

        assertThat(count).isEqualTo(2);
    }

    @Test
    void shouldSearchTicketsByKeyword() {
        User reporter = userRepository.save(
                new User(0, "Rosh", "rosh4@test.com", "CUSTOMER")
        );

        ticketRepository.save(new Ticket(
                "Database issue",
                "Connection is failing",
                TicketStatus.OPEN,
                TicketPriority.HIGH,
                reporter,
                null
        ));

        List<Ticket> results =
                ticketRepository.searchByKeyword("database");

        assertThat(results).hasSize(1);
        assertThat(results.get(0).getTitle())
                .isEqualTo("Database issue");
    }

    @Test
    void demonstrateNPlusOneProblem() {

        // Create 50 different agents and 50 tickets
        for (int i = 1; i <= 50; i++) {

            User agent = new User(
                    "Agent " + i,
                    "agent" + i + "@test.com",
                    "AGENT"
            );

            entityManager.persist(agent);

            Ticket ticket = new Ticket(
                    "Ticket " + i,
                    "Description " + i,
                    TicketStatus.OPEN,
                    TicketPriority.HIGH,
                    null,
                    agent
            );

            entityManager.persist(ticket);
        }

        // Save everything before measuring SELECT queries
        entityManager.flush();

        // Clear persistence context so Hibernate must fetch data again
        entityManager.clear();

        Statistics statistics = entityManagerFactory
                .unwrap(SessionFactory.class)
                .getStatistics();

        statistics.setStatisticsEnabled(true);
        statistics.clear();

        // First query: fetch all tickets
        List<Ticket> tickets = ticketRepository.findAllWithAssigneeUsingEntityGraph();

        // Access each ticket's assignee
        // This triggers additional queries because assignee is LAZY
        for (Ticket ticket : tickets) {
            System.out.println(ticket.getAssignee().getName());
        }

        System.out.println(
                "SQL statements: " + statistics.getPrepareStatementCount()
        );
    }
    @Test
    void shouldRollbackTicketWhenTransactionFails() {

        long ticketsBefore = ticketRepository.count();

        TransactionTemplate transactionTemplate =
                new TransactionTemplate(transactionManager);

        transactionTemplate.setPropagationBehavior(
                TransactionDefinition.PROPAGATION_REQUIRES_NEW
        );

        assertThatThrownBy(() ->
                transactionTemplate.execute(status -> {

                    User reporter = userRepository.save(
                            new User("Rollback User",
                                    "rollback@test.com",
                                    "CUSTOMER")
                    );

                    Ticket ticket = new Ticket(
                            "Rollback ticket",
                            "This ticket should not be saved",
                            TicketStatus.OPEN,
                            TicketPriority.HIGH,
                            reporter,
                            null
                    );

                    ticketRepository.save(ticket);

                    // Force a failure after saving
                    throw new RuntimeException("Simulated failure");
                })
        ).isInstanceOf(RuntimeException.class)
                .hasMessage("Simulated failure");

        entityManager.clear();

        long ticketsAfter = ticketRepository.count();

        assertThat(ticketsAfter).isEqualTo(ticketsBefore);
    }

    @Test
    void shouldFindTicketsWithFilters() {

        User reporter = userRepository.save(
                new User("Filter Reporter", "filter@test.com", "CUSTOMER")
        );

        User agent = userRepository.save(
                new User("Filter Agent", "filteragent@test.com", "AGENT")
        );

        ticketRepository.save(new Ticket(
                "Filtered ticket",
                "Testing filter query",
                TicketStatus.OPEN,
                TicketPriority.HIGH,
                reporter,
                agent
        ));

        Page<TicketListProjection> results =
                ticketRepository.findTicketsWithFilters(
                        TicketStatus.OPEN,
                        TicketPriority.HIGH,
                        PageRequest.of(0, 10)
                );

        assertThat(results.getContent())
                .anySatisfy(ticket -> {
                    assertThat(ticket.getTitle()).isEqualTo("Filtered ticket");
                    assertThat(ticket.getStatus()).isEqualTo(TicketStatus.OPEN);
                    assertThat(ticket.getPriority()).isEqualTo(TicketPriority.HIGH);
                    assertThat(ticket.getAssigneeName()).isEqualTo("Filter Agent");
                });
    }


    @Test
    void shouldCountTicketsByStatus() {

        User reporter = userRepository.save(
                new User("Status Reporter", "status@test.com", "CUSTOMER")
        );

        ticketRepository.save(new Ticket(
                "Status ticket",
                "Testing status count",
                TicketStatus.RESOLVED,
                TicketPriority.MEDIUM,
                reporter,
                null
        ));

        List<StatusCountProjection> results =
                ticketRepository.countTicketsByStatus();

        assertThat(results).anySatisfy(result -> {
            assertThat(result.getStatus()).isEqualTo(TicketStatus.RESOLVED);
            assertThat(result.getCount()).isGreaterThanOrEqualTo(1);
        });
    }


    @Test
    void shouldCountTicketsByAgent() {

        User reporter = userRepository.save(
                new User("Agent Reporter", "agentreporter@test.com", "CUSTOMER")
        );

        User agent = userRepository.save(
                new User("Counting Agent", "countingagent@test.com", "AGENT")
        );

        ticketRepository.save(new Ticket(
                "Agent ticket one",
                "First ticket",
                TicketStatus.OPEN,
                TicketPriority.HIGH,
                reporter,
                agent
        ));

        ticketRepository.save(new Ticket(
                "Agent ticket two",
                "Second ticket",
                TicketStatus.IN_PROGRESS,
                TicketPriority.MEDIUM,
                reporter,
                agent
        ));

        List<AgentTicketCountProjection> results =
                ticketRepository.countTicketsByAgent();

        assertThat(results).anySatisfy(result -> {
            assertThat(result.getAgentId()).isEqualTo(agent.getId());
            assertThat(result.getAgentName()).isEqualTo("Counting Agent");
            assertThat(result.getTicketCount()).isEqualTo(2);
        });
    }


    @Test
    void shouldFindAllTicketsWithAssignee() {

        User reporter = userRepository.save(
                new User("Fetch Reporter", "fetch@test.com", "CUSTOMER")
        );

        User agent = userRepository.save(
                new User("Fetch Agent", "fetchagent@test.com", "AGENT")
        );

        ticketRepository.save(new Ticket(
                "Fetch test ticket",
                "Testing fetch query",
                TicketStatus.OPEN,
                TicketPriority.HIGH,
                reporter,
                agent
        ));

        entityManager.flush();
        entityManager.clear();

        List<Ticket> results = ticketRepository.findAllWithAssignee();

        assertThat(results).anySatisfy(ticket -> {
            assertThat(ticket.getTitle()).isEqualTo("Fetch test ticket");
            assertThat(ticket.getAssignee().getName()).isEqualTo("Fetch Agent");
        });
    }


    @Test
    void shouldFindAllTicketsUsingEntityGraph() {

        User reporter = userRepository.save(
                new User("Graph Reporter", "graph@test.com", "CUSTOMER")
        );

        User agent = userRepository.save(
                new User("Graph Agent", "graphagent@test.com", "AGENT")
        );

        ticketRepository.save(new Ticket(
                "Graph test ticket",
                "Testing EntityGraph",
                TicketStatus.OPEN,
                TicketPriority.HIGH,
                reporter,
                agent
        ));

        entityManager.flush();
        entityManager.clear();

        List<Ticket> results =
                ticketRepository.findAllWithAssigneeUsingEntityGraph();

        assertThat(results).anySatisfy(ticket -> {
            assertThat(ticket.getTitle()).isEqualTo("Graph test ticket");
            assertThat(ticket.getAssignee().getName()).isEqualTo("Graph Agent");
        });
    }

}
