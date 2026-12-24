package com.taskdesk.api.controller;

import com.taskdesk.api.dto.TicketSummaryResponse;
import com.taskdesk.service.ReportService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/reports")
public class ReportController {

    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    @GetMapping("/summary")
    public TicketSummaryResponse getSummary() {
        return reportService.getSummary();
    }
}