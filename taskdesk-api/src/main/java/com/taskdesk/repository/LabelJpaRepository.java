package com.taskdesk.repository;

import com.taskdesk.model.Label;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface LabelJpaRepository extends JpaRepository<Label, Integer> {
    boolean existsByNameIgnoreCase(String name);
    Optional<Label> findByName(String name);
}
