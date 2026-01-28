package com.cpo.reporting.controller;

import com.cpo.reporting.dto.CampaignReportResponse;
import com.cpo.reporting.service.ReportingService;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/reports")
public class ReportingController {

    private final ReportingService reportingService;

    public ReportingController(ReportingService reportingService) {
        this.reportingService = reportingService;
    }

    @GetMapping("/campaigns/{campaignId}")
    public CampaignReportResponse getCampaignReport(@PathVariable UUID campaignId) {
        return reportingService.getCampaignReport(campaignId);
    }
}