package com.taskdesk.repository;

import com.taskdesk.model.Comment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommentJpaRepository extends JpaRepository<Comment, Integer> {
    public List<Comment> findByTicket_Id(Integer ticketId);
}
