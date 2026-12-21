package com.taskdesk.api.validation;

import com.taskdesk.api.dto.TicketRequest;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class UrgentDescriptionValidator
        implements ConstraintValidator<ValidUrgentDescription, TicketRequest> {

    @Override
    public boolean isValid(TicketRequest request, ConstraintValidatorContext context) {

        if (request == null || !"URGENT".equals(request.priority())) {
            return true;
        }

        return request.description() != null
                && request.description().trim().length() >= 20;
    }
}