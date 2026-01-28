package com.cpo.redemption.controller;

import com.cpo.redemption.model.dto.RedemptionRequest;
import com.cpo.redemption.model.dto.RedemptionResponse;
import com.cpo.redemption.service.RedemptionService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/redemptions")
public class RedemptionController {

    private final RedemptionService redemptionService;

    public RedemptionController(RedemptionService redemptionService) {
        this.redemptionService = redemptionService;
    }

    @PostMapping("/campaigns/{campaignId}")
    @ResponseStatus(HttpStatus.CREATED)
    public RedemptionResponse redeemCampaign(@PathVariable UUID campaignId, @Valid @RequestBody RedemptionRequest request) {
        return redemptionService.redeemCampaign(campaignId, request);
    }
}