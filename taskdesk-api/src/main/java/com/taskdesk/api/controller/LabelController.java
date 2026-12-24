package com.taskdesk.api.controller;

import com.taskdesk.api.dto.LabelRequest;
import com.taskdesk.api.dto.LabelResponse;
import com.taskdesk.service.LabelService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/labels")
public class LabelController {
    private final LabelService labelService;

    LabelController(LabelService labelService) {
        this.labelService = labelService;
    }
    @GetMapping
    public List<LabelResponse> getAllLabels(){
        return labelService.getAllLabels();
    }

    @PostMapping
    public LabelResponse createLabel(@RequestBody @Valid LabelRequest labelRequest){
        return labelService.createLabel(labelRequest);
    }
}
