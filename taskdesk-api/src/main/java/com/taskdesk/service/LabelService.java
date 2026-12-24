package com.taskdesk.service;

import com.taskdesk.api.dto.LabelRequest;
import com.taskdesk.api.dto.LabelResponse;
import com.taskdesk.api.exception.InvalidLabelNameException;
import com.taskdesk.api.exception.LabelAlreadyExistsException;
import com.taskdesk.model.Label;
import com.taskdesk.repository.LabelJpaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LabelService {
    private final LabelJpaRepository labelJpaRepository;

    public LabelService(LabelJpaRepository labelJpaRepository) {
        this.labelJpaRepository = labelJpaRepository;
    }
    public List<LabelResponse> getAllLabels(){
        return labelJpaRepository.findAll()
                .stream()
                .map(label -> new LabelResponse( label.getId(), label.getName()))
                .toList();
    }
    public LabelResponse createLabel(LabelRequest request){
        if (request.name() == null || request.name().isBlank()) {
            throw new InvalidLabelNameException("Label name is required");
        }
        String name = request.name().trim();
        if(labelJpaRepository.existsByNameIgnoreCase(name)) {
            throw new LabelAlreadyExistsException("Label already exists: " + name);
        }
        Label label = new Label(name);
        Label savedLabel = labelJpaRepository.save(label);

        return new LabelResponse(savedLabel.getId(), savedLabel.getName());
        }
    }