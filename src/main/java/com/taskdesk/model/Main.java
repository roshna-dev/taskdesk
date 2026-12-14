package com.taskdesk.model;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) throws SQLException {
//        try(Connection connection = DatabaseConnection.getConnection()){
//            JdbcTicketRepository repository = new JdbcTicketRepository(connection);
//            List<Ticket> tickets=repository.findAll();
//            for(Ticket ticket:tickets){
//                System.out.println(ticket);
//            }
//            System.out.println("Connected to repository");
//            Customer c1=new Customer(1,"roshna","roshnadeviraja18@gmail.com","CUSTOMER");
//            Agent a1=new Agent(2,"dev","dev@example.com","AGENT");
//
//            Ticket ticket = new Ticket("Login issue","Cannot able to login","OPEN","HIGH",c1,a1);
//            repository.save(ticket);
//            System.out.println("Saved ticket");
//
//
//        }
//        catch(SQLException e){
//            System.out.println(e.getMessage());
//        }
        Scanner sc = new Scanner(System.in);
        boolean useJdbc = Arrays.asList(args).contains("--jdbc");
        Customer c1;
        Customer c2;
        Agent a1;
        Agent a2;
        User systemUser = new User(
                4, "Taskdesk System", "system@taskdesk.local", "ADMIN"
        );
        if(useJdbc){
            c1= new Customer(1,"roshna","roshnadeviraja18@gmail.com","CUSTOMER");
            c2=c1;
            a1= new Agent(2,"dev","dev@example.com","AGENT");
            a2= new Agent(3,"agi","agi@ymail.com","AGENT");
        }else {
            c1 = new Customer(12, "Rosh", "roshnadevi@gmail.com", "CUSTOMER");
            c2 = new Customer(15, "Agi", "jagilan@ymail.com", "CUSTOMER");
            a1 = new Agent(2, "Dev", "dev@gmail.com", "AGENT");
            a2 = new Agent(3, "Jagan", "jagan@ymail.com", "AGENT");
        }

        Ticket t1 = new Ticket("Login Issue", "Cannot log in even with the correct password", "OPEN", "HIGH", c1, a1);
        Ticket t2 = new Ticket("Slow dashboard", "Dashboard takes more than 10 seconds to load.", "OPEN", "MEDIUM", c2, a1);
        Ticket t3 = new Ticket("Edit profile", "Cannot update profile picture", "IN_PROGRESS", "LOW", c1, a2);
        Ticket t4 = new Ticket("Payment failure", "Payment fails after clicking the Pay Now button", "RESOLVED", "URGENT", c2, a2);
        Ticket t5 = new Ticket("Password reset", "Password reset email is not being received", "OPEN", "HIGH", c1, a2);

      // TicketRepository ticketRepository = new InMemoryTicketRepository();
        TicketRepository ticketRepository;
        Connection connection = null;
        if (useJdbc) {
            connection = DatabaseConnection.getConnection();
            ticketRepository = new JdbcTicketRepository(connection);
            System.out.println("Using JDBC repository");
        } else {
            ticketRepository = new InMemoryTicketRepository();
            System.out.println("Using in-memory repository");
            ticketRepository.save(t1);
            ticketRepository.save(t2);
            ticketRepository.save(t3);
            ticketRepository.save(t4);
            ticketRepository.save(t5);
        }
        int ch = 0;
        while (ch != 6) {
            System.out.println("\n========== TASKDESK ==========");
            System.out.println("1. Create a ticket");
            System.out.println("2. List all tickets");
            System.out.println("3. Assign a ticket");
            System.out.println("4. Change ticket status");
            System.out.println("5. Add a comment");
            System.out.println("6. Quit");

            System.out.print("Enter your choice: ");
            ch = sc.nextInt();
            switch (ch) {
                case 1: {
                    sc.nextLine();
                    System.out.println("Creating a ticket..");
                    System.out.println("Enter title:");
                    String title = sc.nextLine();
                    System.out.println("Enter description:");
                    String description = sc.nextLine();
                    System.out.println("Enter priority:");
                    String priority = sc.nextLine();

                    String status = "OPEN";
                    Customer reporter = c1;
                    Agent assignee = a2;

                    Ticket newTicket = new Ticket(title, description, status, priority, reporter, assignee);
                    ticketRepository.save(newTicket);
                    System.out.println("Ticket created successfully");
                    System.out.println(newTicket.toString());
                    break;
                }
                case 2: {
                    System.out.println("Listing all tickets...");
                    for (Ticket t : ticketRepository.findAll()) {
                        System.out.println(t);
                        List<Comment> comments=ticketRepository.findCommentsByTicketId(t.getId());
                        for (Comment c : comments) {
                            System.out.println(c);
                        }
                    }

                    break;
                }
                case 3: {
                    System.out.println("Assigning a agent...");
                    System.out.println("Enter ticket id:");
                    int id = sc.nextInt();

                    Ticket ticket = ticketRepository.findById(id)
                            .orElseThrow(() ->
                                    new TicketNotFoundException("Ticket ID " + id + " not found"));

                    ticketRepository.assignAndComment(id,a1,systemUser);
                    System.out.println("Ticket assigned successfully");
                    break;
                }
                case 4: {
                    System.out.println("Changing ticket status");
                    System.out.println("Enter ticket id:");
                    int id = sc.nextInt();

                     Ticket ticket =ticketRepository.findById(id)
                             .orElseThrow(() ->
                                     new TicketNotFoundException("Ticket ID " + id + " not found"));
                            sc.nextLine();
                            System.out.println("Enter ticket status:");
                            String status = sc.nextLine();
                            boolean updated = ticket.changeStatus(status);

                            if (updated) {
                                ticketRepository.update(ticket);
                                System.out.println("Ticket updated successfully");
                            } else {
                                System.out.println("Ticket status not updated");
                            }
                            break;
                        }

                case 5: {
                    System.out.println("Adding a comment");
                    System.out.println("Enter ticket ID:");
                    int id = sc.nextInt();

                    sc.nextLine();

            Ticket ticket =ticketRepository.findById(id)
                    .orElseThrow(() ->
                            new TicketNotFoundException("Ticket ID " + id + " not found"));

                            System.out.println("Enter your comment:");
                            String body = sc.nextLine();

                            Comment comment = new Comment(ticket, ticket.getReporter(), body);
                            Comment savedComment = ticketRepository.saveComment(comment);

                            System.out.println("Comment added successfully");
                            System.out.println(savedComment);
                            break;
                        }
                case 6: {
                    System.out.println("Exiting the application...");
                    break;
                }
            }
            if (ch >= 1 && ch <= 6) {
                System.out.println("You selected option " + ch);
            } else {
                System.out.println("Invalid choice! Please enter a number between 1 and 6.");
            }
        }
        List<Ticket> allTickets = ticketRepository.findAll();
        System.out.println("Open tickets per agent:");
        System.out.println(openTicketsPerAgent(allTickets));
        System.out.println("Average age of open tickets:");
        System.out.println(averageAgeOfOpenTickets(allTickets));
        System.out.println("Three oldest unresolved tickets:");
        System.out.println(threeOldestUnresolvedTickets(allTickets));
        System.out.println("Tickets resolved in last seven days");
        System.out.println(ticketsResolvedInLastSevenDays(allTickets));

        List<Ticket> sortedTickets = new ArrayList<>(allTickets);

        sortTicketsByPriority(sortedTickets);

        System.out.println("Tickets sorted by priority:");
        sortedTickets.forEach(System.out::println);

        sc.close();
        if(connection != null) {
            connection.close();
        }
        // System.out.println(t1.changeStatus("IN_PROGRESS"));
        // System.out.println(t1.getStatus());
        //filterTickets(tickets,ticket-> ticket.getPriority().equalsIgnoreCase("URGENT"));
        //filterTickets(tickets,ticket ->ticket.getAssignee() == a1);

//        System.out.println(t1.equals(t2));
//        System.out.println(t2.hashCode());
    }
//    public static void filterTickets(List<Ticket> tickets, TicketFilter filter) {
//        for(Ticket ticket:tickets) {
//            if(filter.matches(ticket)) {
//                System.out.println(ticket);
//            }
//        }
//    }

    public static Map<String,Long> openTicketsPerAgent(List<Ticket> tickets) {
       Map<String,Long> result = tickets.stream()
                .filter(t->t.getStatus().equalsIgnoreCase("OPEN"))
                //.filter(t->t.getAssignee() !=null);
                .collect(Collectors.groupingBy(t->t.getAssignee().getName(),Collectors.counting()));
       return result;
    }
    public static double averageAgeOfOpenTickets(List<Ticket> tickets) {
        double average=tickets.stream()
                .filter(t-> t.getStatus().equalsIgnoreCase("OPEN"))
                .mapToDouble(t->(System.currentTimeMillis()-t.getCreatedAt().getTime())/3600000.0)
                .average()
                .orElse(0.0);
        return average;

           }
    public static List<Ticket> threeOldestUnresolvedTickets(List<Ticket> tickets) {
        List<Ticket> result = tickets.stream()
                .filter(t-> !t.getStatus().equalsIgnoreCase("RESOLVED") && !t.getStatus().equalsIgnoreCase("CLOSED"))
                .sorted(Comparator.comparing(Ticket::getCreatedAt))
                .limit(3)
                .toList();
        return result;
    }
    public static List<Ticket> ticketsResolvedInLastSevenDays(List<Ticket> tickets) {
        Date sevenDaysAgo = new Date(System.currentTimeMillis() - (7L * 24 * 60 * 60 * 1000));
        List<Ticket> result = tickets.stream()
                .filter(t->t.getStatus().equalsIgnoreCase("RESOLVED"))
                .filter(t->!t.getUpdatedAt().before(sevenDaysAgo))
                .toList();
        return result;
    }
    public static void sortTicketsByPriority(List<Ticket> tickets){
        Comparator<String> priorityOrder = Comparator.comparingInt(priority -> {
            return switch (priority.toUpperCase()) {
                case "URGENT" -> 1;
                case "HIGH" -> 2;
                case "MEDIUM" -> 3;
                case "LOW" -> 4;
                default -> 5;
            };
        });
        tickets.sort(Comparator.comparing(Ticket::getPriority, priorityOrder).thenComparing(Ticket::getCreatedAt));

    }
}
