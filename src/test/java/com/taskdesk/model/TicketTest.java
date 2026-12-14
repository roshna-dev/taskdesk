package com.taskdesk.model;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.sql.SQLException;
import java.sql.Connection;

import static org.junit.jupiter.api.Assertions.*;
public class TicketTest {
    private Ticket createTicket(String status){
        User reporter = new Customer(1,"Rosh","rosh@example.com","CUSTOMER");
        User assignee = new Agent(1,"Dev","dev@example.com","AGENT");
        return new Ticket("Login issue","Unable to login",status,"HIGH",reporter, assignee);
    }
    private Ticket createTicket(String status, String priority) {
        User reporter = new Customer(1, "Rosh", "rosh@example.com", "CUSTOMER");
        User assignee = new Agent(1, "Dev", "dev@example.com", "AGENT");

        return new Ticket("Login issue", "Unable to login",
                status, priority, reporter, assignee);
    }
//tests written here
    @Test
    void openToInProgress(){
        Ticket t=createTicket("OPEN");
        assertTrue(t.changeStatus("IN_PROGRESS"));
        assertEquals("IN_PROGRESS",t.getStatus());
    }

    @Test
    void inProgressToResolved(){
        Ticket t=createTicket("IN_PROGRESS");
        assertTrue(t.changeStatus("RESOLVED"));
        assertEquals("RESOLVED",t.getStatus());
    }

    @Test
    void resolvedToOpen(){
        Ticket t=createTicket("RESOLVED");
        assertTrue(t.changeStatus("OPEN"));
        assertEquals("OPEN",t.getStatus());
    }

    @Test
    void resolvedToClosed(){
        Ticket t=createTicket("RESOLVED");
        assertTrue(t.changeStatus("CLOSED"));
        assertEquals("CLOSED",t.getStatus());
    }

    @Test
    void openToResolved(){
        Ticket t=createTicket("OPEN");
        assertThrows(InvalidTransitionException.class,()->t.changeStatus("RESOLVED"));
    }

    @Test
    void openToClosed(){
        Ticket t=createTicket("OPEN");
        assertThrows(InvalidTransitionException.class,()->t.changeStatus("CLOSED"));
    }

    @Test
    void inProgressToClosed(){
        Ticket t=createTicket("IN_PROGRESS");
        assertThrows(InvalidTransitionException.class,()->t.changeStatus("CLOSED"));
    }

    @Test
    void closedToOpen(){
        Ticket t=createTicket("CLOSED");
        assertThrows(InvalidTransitionException.class,()->t.changeStatus("OPEN"));
    }

    @Test
    void closedToInProgress(){
        Ticket t=createTicket("CLOSED");
        assertThrows(InvalidTransitionException.class,()->t.changeStatus("IN_PROGRESS"));
    }

    @Test
    void closedToResolved(){
        Ticket t=createTicket("CLOSED");
        assertThrows(InvalidTransitionException.class,()->t.changeStatus("RESOLVED"));
    }

    @Test
    void inProgressToOpen(){
        Ticket t=createTicket("IN_PROGRESS");
        assertThrows(InvalidTransitionException.class,()->t.changeStatus("OPEN"));
    }

    @Test
    void nullReturnsFalse(){
        Ticket t=createTicket("OPEN");
        assertFalse(t.changeStatus(null));
        assertEquals("OPEN",t.getStatus());
    }

    @Test
    void openTicketsPerAgentTest(){
        User reporter = new Customer(1,"Rosh","rosh@example.com","CUSTOMER");
        User agent1 = new Agent(2,"AGENT A", "abcd@example.com","AGENT");
        User agent2 = new Agent(3, "AGENT B", "xyz@gmail.com","AGENT");

        List<Ticket> tickets = List.of(new Ticket("Login","Login issue","OPEN","HIGH",reporter,agent1),
        new Ticket("Payment","payment issue","OPEN","URGENT",reporter,agent1),
        new Ticket("Profile","Profile issue","OPEN","LOW",reporter,agent2),
        new Ticket("Dashboard","Dashboard issue","RESOLVED","MEDIUM",reporter,agent2));

        Map<String,Long> result = Main.openTicketsPerAgent(tickets);

        assertEquals(2L, result.get("AGENT A"));
        assertEquals(1L,result.get("AGENT B"));
    }

    @Test
    void averageAgeOfOpenTicketsTest(){
        Ticket t1=createTicket("OPEN");
        Ticket t2=createTicket("OPEN");
        Ticket t3=createTicket("IN_PROGRESS");

        List<Ticket> tickets = List.of(t1,t2,t3);

        double result = Main.averageAgeOfOpenTickets(tickets);
        assertTrue(result>=0.0);
    }

    @Test
    void threeOldestUnresolvedTicketsTest(){
        Ticket t1=createTicket("OPEN");
        Ticket t2=createTicket("IN_PROGRESS");
        Ticket t3=createTicket("RESOLVED");
        Ticket t4=createTicket("OPEN");

        t1.setCreatedAt(new Date(1000));
        t2.setCreatedAt(new Date(2000));
        t3.setCreatedAt(new Date(500));
        t4.setCreatedAt(new Date(3000));

        List<Ticket> tickets = List.of(t4,t3,t2,t1);

        List<Ticket> result =Main.threeOldestUnresolvedTickets(tickets);
        assertEquals(3, result.size());
        assertEquals(t1,result.get(0));
        assertEquals(t2,result.get(1));
        assertEquals(t4,result.get(2));
    }

    @Test
    void ticketsResolvedInLastSevenDaysTest(){
        Ticket t1=createTicket("OPEN");
        Ticket t2=createTicket("RESOLVED");
        Ticket t3 = createTicket("RESOLVED");

        List<Ticket> tickets = List.of(t1,t2,t3);

        List<Ticket> result = Main.ticketsResolvedInLastSevenDays(tickets);
        assertEquals(2, result.size());
        assertTrue(result.contains(t1));
        assertTrue(result.contains(t2));
        assertTrue(result.contains(t3));
    }

    @Test
    void sortTicketsByPriorityTest(){
        Ticket low=createTicket("OPEN","LOW");
        Ticket urgent = createTicket("OPEN","URGENT");
        Ticket medium =  createTicket("OPEN","MEDIUM");
        Ticket high = createTicket("OPEN","HIGH");

        List<Ticket> tickets = new ArrayList<>(List.of(low,urgent,medium,high));

        Main.sortTicketsByPriority(tickets);
        assertEquals(urgent,tickets.get(0));
        assertEquals(high,tickets.get(1));
        assertEquals(medium,tickets.get(2));
        assertEquals(low,tickets.get(3));

    }

    @Test
    void assignAndCommentRollsBackWhenCommentFailsTest() throws SQLException{
        try(Connection connection = DatabaseConnection.getConnection()){
            JdbcTicketRepository repository = new JdbcTicketRepository(connection);
            User reporter = new User(1,"roshna","roshnadeviraja18@gmail.com","CUSTOMER");
            User assignee = new User(3,"agi","agi@ymail.com","AGENT");

            User invalidSystemUser = new User(9999,"invalid system","invalid@system.com","ADMIN");

            Ticket ticket = new Ticket("Test Ticket","Comment fail and rollback","OPEN","HIGH",reporter,null);
            repository.save(ticket);

            assertThrows(RuntimeException.class,()->
                repository.assignAndComment(ticket.getId(),assignee,invalidSystemUser));

            Ticket result=repository.findById(ticket.getId()).orElseThrow();
            assertNull(result.getAssignee());

            assertTrue(repository.findCommentsByTicketId(ticket.getId()).isEmpty());
            repository.delete(ticket.getId());
        }
    }
}
