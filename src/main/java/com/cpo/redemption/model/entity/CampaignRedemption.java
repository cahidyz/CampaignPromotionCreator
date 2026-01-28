package com.cpo.redemption.model.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "campaign_redemption")
public class CampaignRedemption {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "campaign_id", nullable = false)
    private UUID campaignId;

    @Column(name = "subscriber_id", nullable = false)
    private UUID subscriberId;

    @Column(name = "redeemed_at", nullable = false)
    private Instant redeemedAt;

    @Column(nullable = false)
    private String channel;

    @Column(name = "applied_amount")
    private BigDecimal appliedAmount;

    public CampaignRedemption() {
    }

    public CampaignRedemption(UUID campaignId, UUID subscriberId, String channel) {
        this.campaignId = campaignId;
        this.subscriberId = subscriberId;
        this.redeemedAt = Instant.now();
        this.channel = channel;
    }


    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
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

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public BigDecimal getAppliedAmount() {
        return appliedAmount;
    }

    public void setAppliedAmount(BigDecimal appliedAmount) {
        this.appliedAmount = appliedAmount;
    }
}