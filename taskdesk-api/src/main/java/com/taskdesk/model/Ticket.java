package com.taskdesk.model;

import com.taskdesk.api.exception.InvalidStatusTransitionException;
import jakarta.persistence.*;
import java.util.Date;
import java.util.*;


@Entity
@Table(name="tickets")
public class Ticket {
    //private static int nextId =1;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(nullable = false, length = 150)
    private String title;
    @Column(nullable = false, length = 2000)
    private String description;
    @Column(nullable = false, length = 20)
    @Enumerated(EnumType.STRING)
    private TicketStatus status;
    @Column(nullable = false, length = 20)
    @Enumerated(EnumType.STRING)
    private TicketPriority priority;
    @ManyToOne
    @JoinColumn(name="reporter_id")
    private User reporter;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="assignee_id")
    private User assignee;
    @Temporal(TemporalType.TIMESTAMP)
    @Column(nullable = false, updatable = false)
    private Date createdAt;
    @Temporal(TemporalType.TIMESTAMP)
    @Column(nullable = false)
    private Date updatedAt;
    @OneToMany(mappedBy = "ticket", cascade = CascadeType.ALL)
    private List<Comment> comments = new ArrayList<>();
    @ManyToMany
    @JoinTable(
            name = "ticket_labels",
            joinColumns = @JoinColumn(name = "ticket_id"),
            inverseJoinColumns = @JoinColumn(name = "label_id")
    )
    private Set<Label> labels = new HashSet<>();

    public Ticket() {}

    public Ticket(String title, String description, TicketStatus status, TicketPriority priority, User reporter, User assignee) {
        //this.id = nextId++;
        this.title = title;
        this.description = description;
        this.status = status;
        this.priority = priority;
        this.reporter = reporter;
        this.assignee = assignee;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getTitle() {
        return title;
    }
        public void setTitle(String title) {
        this.title = title;
    }
    public String getDescription() {
        return description;
    }
        public void setDescription(String description) {
        this.description = description;
    }
    public TicketStatus getStatus() {
        return status;
    }
        public void setStatus(TicketStatus status) {
        this.status = status;
    }
    public TicketPriority getPriority() {
        return priority;}
        public void setPriority(TicketPriority priority) {
        this.priority = priority;
    }
    public User getReporter() {
        return reporter;
    }
        public void setReporter(User reporter) {
        this.reporter = reporter;
    }
    public User getAssignee() {
        return assignee;
    }
    public void setAssignee(User assignee) {
        this.assignee = assignee;}
    public Date getCreatedAt() {
        return createdAt;
    }
    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }
    public Date getUpdatedAt() {
        return updatedAt;
    }
    public void setUpdatedAt(Date updatedAt) {
        this.updatedAt = updatedAt;
    }
    @PrePersist
    protected void onCreate() {
        Date now = new Date();

        createdAt = now;
        updatedAt = now;
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = new Date();
    }
    public Set<Label> getLabels() {
        return labels;
    }

    public void addLabel(Label label) {
        labels.add(label);
        label.getTickets().add(this);
    }

    public void removeLabel(Label label) {
        labels.remove(label);
        label.getTickets().remove(this);
    }
    public boolean changeStatus(TicketStatus newStatus) {
        if (newStatus == null) return false;

        else if (status == TicketStatus.OPEN && newStatus ==TicketStatus.IN_PROGRESS) {
            status = newStatus;
            return true;
        } else if (status == TicketStatus.IN_PROGRESS && newStatus ==TicketStatus.RESOLVED) {
            status = newStatus;;
            return true;
        } else if (status == TicketStatus.RESOLVED && newStatus ==TicketStatus.OPEN) {
            status = newStatus;
            return true;
        } else if (status == TicketStatus.RESOLVED && newStatus ==TicketStatus.CLOSED) {
            status = newStatus;
            return true;
        } else {
            throw new InvalidStatusTransitionException(("Cannot change status from "+status+" to "+newStatus));
        }
    }
    public void addComment(Comment comment){
        comments.add(comment);
        comment.setTicket(this);
    }

    public List<Comment> getComments() {
        return comments;
    }

    @Override
    public boolean equals(Object obj) {
        if(this==obj) return true;
        if(obj==null || getClass()!=obj.getClass()) return false;

        Ticket t=(Ticket)obj;
        return this.id==t.id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }

    @Override
    public String toString(){
        return "Ticket:{id: "+id+", Title: "+title+", Description: "+description+", Status: "+status+", Priority: "+priority+", Reporter: "+reporter+", Assignee: "+assignee+", Created at: "+createdAt+", Updated at: "+updatedAt+"}";
    }
}
