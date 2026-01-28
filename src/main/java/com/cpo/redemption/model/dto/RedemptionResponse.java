package com.cpo.redemption.model.dto;

import java.time.Instant;
import java.util.UUID;

public class RedemptionResponse {

    private UUID redemptionId;

    private UUID campaignId;

    private UUID subscriberId;

    private Instant redeemedAt;

    private String message;

    // Constructors
    public RedemptionResponse() {
    }

    public RedemptionResponse(UUID redemptionId, UUID campaignId,
                              UUID subscriberId, Instant redeemedAt, String message) {
        this.redemptionId = redemptionId;
        this.campaignId = campaignId;
        this.subscriberId = subscriberId;
        this.redeemedAt = redeemedAt;
        this.message = message;
    }

    // Getters and setters
    public UUID getRedemptionId() {
        return redemptionId;
    }

    public void setRedemptionId(UUID redemptionId) {
        this.redemptionId = redemptionId;
    }

    public UUID getCampaignId() {
        return campaignId;
    }

    public void setCampaignId(UUID campaignId) {
        this.campaignId = campaignId;
    }

    public UUID getSubscriberId() {
        return subscriberId;
    }

    public void setSubscriberId(UUID subscriberId) {
        this.subscriberId = subscriberId;
    }

    public Instant getRedeemedAt() {
        return redeemedAt;
    }

    public void setRedeemedAt(Instant redeemedAt) {
        this.redeemedAt = redeemedAt;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}