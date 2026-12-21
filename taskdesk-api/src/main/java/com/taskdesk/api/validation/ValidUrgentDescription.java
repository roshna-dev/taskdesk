package com.taskdesk.api.validation;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

    @Documented
    @Constraint(validatedBy = UrgentDescriptionValidator.class)
    @Target(ElementType.TYPE)
    @Retention(RetentionPolicy.RUNTIME)
    public @interface ValidUrgentDescription {

        String message() default "URGENT tickets need a description of at least 20 characters";

        Class<?>[] groups() default {};

        Class<? extends Payload>[] payload() default {};
    }
