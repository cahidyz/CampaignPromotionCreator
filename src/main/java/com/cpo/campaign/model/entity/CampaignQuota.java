package com.cpo.campaign.model.entity;

import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name = "campaign_quota")
public class CampaignQuota {

    @Id
    @Column(name = "campaign_id")
    private UUID campaignId;

    @Column(nullable = false)
    private Integer remaining;

    @Version
    @Column(nullable = false)
    private Integer version;


    public CampaignQuota() {
    }

    public CampaignQuota(UUID campaignId, Integer totalQuota) {
        this.campaignId = campaignId;
        this.remaining = totalQuota;
    }


    public UUID getCampaignId() {
        return campaignId;
    }

    public void setCampaignId(UUID campaignId) {
        this.campaignId = campaignId;
    }

    public Integer getRemaining() {
        return remaining;
    }

    public void setRemaining(Integer remaining) {
        this.remaining = remaining;
    }

    public Integer getVersion() {
        return version;
    }

    public void setVersion(Integer version) {
        this.version = version;
    }

    public boolean hasQuota() {
        return remaining > 0;
    }

    public boolean decrement() {
        if (remaining <= 0) {
            return false;
        }
        remaining--;
        return true;
    }
}