package com.cpo.campaign.controller;

import com.cpo.campaign.model.dto.CampaignCreateRequest;
import com.cpo.campaign.model.dto.CampaignResponse;
import com.cpo.campaign.model.dto.CampaignUpdateRequest;
import com.cpo.campaign.model.entity.CampaignStatus;
import com.cpo.campaign.service.CampaignService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/campaigns")
public class CampaignController {

    private final CampaignService campaignService;

    public CampaignController(CampaignService campaignService) {
        this.campaignService = campaignService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CampaignResponse createCampaign(@Valid @RequestBody CampaignCreateRequest request) {
        return campaignService.createCampaign(request);
    }

    @GetMapping("/{id}")
    public CampaignResponse getCampaign(@PathVariable UUID id) {
        return campaignService.getCampaign(id);
    }

    @GetMapping
    public List<CampaignResponse> getCampaigns(@RequestParam(required = false) CampaignStatus status) {
        if (status != null) {
            return campaignService.getCampaignsByStatus(status);
        }
        return campaignService.getAllCampaigns();
    }

    @PutMapping("/{id}")
    public CampaignResponse updateCampaign(@PathVariable UUID id, @Valid @RequestBody CampaignUpdateRequest request) {
        return campaignService.updateCampaign(id, request);
    }

    @PatchMapping("/{id}/status")
    public CampaignResponse updateStatus(@PathVariable UUID id, @RequestParam CampaignStatus newStatus) {
        return campaignService.updateStatus(id, newStatus);
    }

    @DeleteMapping("/{id}")
    public void deleteCampaign(@PathVariable UUID id) {
        campaignService.deleteCampaign(id);
    }
}