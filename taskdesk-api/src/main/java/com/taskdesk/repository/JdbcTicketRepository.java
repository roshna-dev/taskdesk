package com.taskdesk.repository;

import com.taskdesk.api.exception.TicketNotFoundException;
import com.taskdesk.model.*;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class JdbcTicketRepository implements TicketRepository {
    private final Connection connection;

    public JdbcTicketRepository(Connection connection) {
        this.connection = connection;
    }

    @Override
    public List<Ticket> findAll() {
        String sql = """
                SELECT t.*,
                       r.name AS reporter_name,
                       r.email AS reporter_email,
                       r.role AS reporter_role,
                       a.name AS assignee_name,
                       a.email AS assignee_email,
                       a.role AS assignee_role
                       FROM tickets t JOIN users r on t.reporter_id=r.id LEFT JOIN users a on t.assignee_id =a.id
                       """;
        List<Ticket> tickets = new ArrayList<>();

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            try (ResultSet result = statement.executeQuery()) {
                while (result.next()) {
                    int id = result.getInt("id");
                    String title = result.getString("title");
                    String description = result.getString("description");
                    String priority = result.getString("priority");
                    User reporter = new User(
                            result.getInt("reporter_id"),
                            result.getString("reporter_name"),
                            result.getString("reporter_email"),
                            result.getString("reporter_role")
                    );
                    User assignee = null;
                    if (result.getObject("assignee_id") != null) {
                        assignee = new User(
                                result.getInt("assignee_id"),
                                result.getString("assignee_name"),
                                result.getString("assignee_email"),
                                result.getString("assignee_role")
                        );
                    }
                    Ticket ticket = new Ticket(title, description, TicketStatus.valueOf(result.getString("status")), TicketPriority.valueOf(priority), reporter, assignee);
                    ticket.setId(id);
                    ticket.setCreatedAt(result.getTimestamp("created_at"));
                    ticket.setUpdatedAt(result.getTimestamp("updated_at"));

                    tickets.add(ticket);
                }
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return tickets;
    }

    @Override
    public Optional<Ticket> findById(int id) {
        String sql = """
                SELECT t.*,
                r.name AS reporter_name,
                r.email AS reporter_email,
                r.role AS reporter_role,
                a.name AS assignee_name,
                a.email AS assignee_email,
                a.role AS assignee_role
                FROM tickets t JOIN users r ON t.reporter_id=r.id LEFT JOIN users a ON t.assignee_id=a.id
                WHERE t.id=?""";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            try (ResultSet result = statement.executeQuery()) {
                if (result.next()) {
                    int ticketId = result.getInt("id");
                    String title = result.getString("title");
                    String description = result.getString("description");
                    String priority = result.getString("priority");
                    User reporter = new User(
                            result.getInt("reporter_id"),
                            result.getString("reporter_name"),
                            result.getString("reporter_email"),
                            result.getString("reporter_role")
                    );
                    User assignee = null;
                    if(result.getObject("assignee_id")!=null){
                        assignee = new User(
                                result.getInt("assignee_id"),
                                result.getString("assignee_name"),
                                result.getString("assignee_email"),
                                result.getString("assignee_role")
                        );
                    }
                    Ticket ticket = new Ticket(title, description, TicketStatus.valueOf(result.getString("status")), TicketPriority.valueOf(priority),reporter,assignee);
                    ticket.setId(ticketId);
                    ticket.setCreatedAt(result.getTimestamp("created_at"));
                    ticket.setUpdatedAt(result.getTimestamp("updated_at"));

                    return Optional.of(ticket);
                }

            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return Optional.empty();
    }

    @Override
    public Ticket save(Ticket ticket) {
        String sql= """
                INSERT INTO tickets(title,description,status,priority,reporter_id,assignee_id) VALUES (?,?,?,?,?,?)""";
        try(PreparedStatement statement = connection.prepareStatement(sql,PreparedStatement.RETURN_GENERATED_KEYS)){
            statement.setString(1,ticket.getTitle());
            statement.setString(2,ticket.getDescription());
            statement.setString(3,ticket.getStatus().name());
            statement.setString(4,ticket.getPriority().name());
            statement.setInt(5,ticket.getReporter().getId());
            if(ticket.getAssignee()!=null){
                statement.setInt(6,ticket.getAssignee().getId());
            }
            else{
                statement.setNull(6, Types.INTEGER);
            }
            statement.executeUpdate();
            try(ResultSet result = statement.getGeneratedKeys()){
                if(result.next()){
                    int generatedId = result.getInt(1);
                    ticket.setId(generatedId);

                }
            }


        }catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return ticket;
    }
    @Override
    public void update(Ticket ticket) {
        String sql= """
                UPDATE tickets SET title=?,description=?,status=?,priority=?,reporter_id=?,assignee_id=?,updated_at=? WHERE id=?""";
        try(PreparedStatement statement = connection.prepareStatement(sql)){
            statement.setString(1,ticket.getTitle());
            statement.setString(2,ticket.getDescription());
            statement.setString(3,ticket.getStatus().name());
            statement.setString(4,ticket.getPriority().name());
            statement.setInt(5,ticket.getReporter().getId());
            if(ticket.getAssignee()!=null){
                statement.setInt(6,ticket.getAssignee().getId());
            }
            else{
                statement.setNull(6,Types.INTEGER);
            }
            statement.setTimestamp(7,new Timestamp(ticket.getUpdatedAt().getTime()));
            statement.setInt(8,ticket.getId());

            statement.executeUpdate();

        } catch(SQLException e){
            System.out.println(e.getMessage());
        }
    }
    @Override
    public void delete(int id) {
        String sql= """
                DELETE FROM tickets WHERE id=?""";
        try(PreparedStatement statement=connection.prepareStatement(sql)){
            statement.setInt(1,id);
            statement.executeUpdate();

        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
    }

    @Override
    public Comment saveComment(Comment comment) {
        String sql = """
                INSERT INTO comments(ticket_id,author_id,body) VALUES (?,?,?)""";
        try (PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            statement.setInt(1, comment.getTicket().getId());
            statement.setInt(2, comment.getAuthor().getId());
            statement.setString(3, comment.getBody());

            statement.executeUpdate();
            try(ResultSet result = statement.getGeneratedKeys()){
                if(result.next()){
                    comment.setId(result.getInt(1));
                }
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return comment;
    }

    @Override
    public List<Comment> findCommentsByTicketId(int ticketId) {
        String sql= """
                SELECT c.*,
                       u.name AS author_name,
                       u.email AS author_email,
                       u.role AS author_role
                       FROM comments c
                       JOIN users u ON c.author_id = u.id
                       WHERE c.ticket_id = ?
                       ORDER BY c.created_at
                       """;
        List<Comment> comments = new ArrayList<>();
        try(PreparedStatement statement= connection.prepareStatement(sql)){
            statement.setInt(1,ticketId);
            try(ResultSet result=statement.executeQuery()){
                while(result.next()){
                    Ticket ticket =findById(ticketId).orElse(null);

                    if(ticket == null){
                        return comments;
                    }
                    User author=new User(
                            result.getInt("author_id"),
                            result.getString("author_name"),
                            result.getString("author_email"),
                            result.getString("author_role")
                    );

                    Comment comment = new Comment(ticket,author,result.getString("body"));
                    comment.setId(result.getInt("id"));
                    comment.setCreatedAt(result.getTimestamp("created_at"));
                    comments.add(comment);
                }
            }

        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
        return comments;
    }
    public void assignAndComment(int ticketId,User assignee,User systemUser) {
        String updateSql= """
                UPDATE tickets SET assignee_id=?, updated_at=? WHERE id=?
                """;
        String commentSql= """
                INSERT INTO comments(ticket_id,author_id,body) VALUES (?,?,?)
                """;
        try {
            connection.setAutoCommit(false);
            try (PreparedStatement statement = connection.prepareStatement(updateSql)) {
                statement.setInt(1, assignee.getId());
                statement.setTimestamp(2, new Timestamp(System.currentTimeMillis()));
                statement.setInt(3, ticketId);

                int rowsUpdated = statement.executeUpdate();

                if (rowsUpdated == 0) {
                    throw new TicketNotFoundException("Ticket not found");
                }

            }
            try (PreparedStatement statement = connection.prepareStatement(commentSql)) {
                statement.setInt(1, ticketId);
                statement.setInt(2, systemUser.getId());
                statement.setString(3, "Ticket assigned to: " + assignee.getName());

                statement.executeUpdate();
            }
            connection.commit();
        }
            catch(SQLException | RuntimeException e){
            try {
                connection.rollback();
            }catch(SQLException se){
                e.addSuppressed(se);
            }
                throw new RuntimeException("Failed to assign ticket and add comment");
            }
        }
    }
