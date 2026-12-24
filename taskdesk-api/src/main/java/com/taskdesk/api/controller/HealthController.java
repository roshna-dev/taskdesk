package com.taskdesk.api.controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.Map;

    @RestController
    @RequestMapping("/api") //base url
    public class HealthController {

        @GetMapping("/health") //required route
        public Map<String, Object> health() {
            return Map.of(
                    "status", "UP",
                    "serverTime", LocalDateTime.now()
            );
        }
    }
