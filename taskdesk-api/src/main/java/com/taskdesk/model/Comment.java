package com.taskdesk.model;

import jakarta.persistence.*;

import java.util.Date;
@Entity
@Table(name ="comments")
public class Comment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @ManyToOne
    @JoinColumn(name ="ticket_id")
    private Ticket ticket;
    @ManyToOne
    @JoinColumn(name="author_id")
    private User author;
    private String body;
    private Date createdAt;

    public Comment() {}

    public Comment(Ticket ticket, User author, String body) {
        this.ticket=ticket;
        this.author=author;
        this.body=body;
        this.createdAt=new Date();
    }
    public int getId(){
        return id;
    }
    public void setId(int id){
        this.id=id;
    }
    public Ticket getTicket(){
        return ticket;
    }
    //    public void setTicket(String ticket){
//        this.ticket=ticket;
//    }
    public User getAuthor(){
        return author;
    }
    //    public void setAuthor(String author){
//        this.author=author;
//    }
    public String getBody(){
        return body;
    }
    //    public void setBody(String body){
//        this.body=body;
//    }
    public Date getCreatedAt(){
        return createdAt;
    }
    public void setCreatedAt(Date createdAt){
        this.createdAt=createdAt;
    }

    @Override
    public String toString() {
        return "Comment {id=" + id + ", ticket=" + ticket + ", author=" + author + ", body=" + body+ ", createdAt=" + createdAt + "}";
    }
}
