package com.taskdesk.api.dto;

import jakarta.validation.constraints.NotBlank;

public record LabelRequest(
        @NotBlank(message ="Label is required")
        String name
){
}
