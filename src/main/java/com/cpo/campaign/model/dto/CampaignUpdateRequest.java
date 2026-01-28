package com.cpo.campaign.model.dto;

import com.cpo.campaign.model.entity.CampaignStatus;

public class CampaignUpdateRequest {

    private String name;

    private String description;

    private CampaignStatus status;

    public CampaignUpdateRequest() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public CampaignStatus getStatus() {
        return status;
    }

    public void setStatus(CampaignStatus status) {
        this.status = status;
    }
}