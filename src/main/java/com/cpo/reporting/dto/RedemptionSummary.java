package com.cpo.reporting.dto;

import java.time.Instant;
import java.util.UUID;

public class RedemptionSummary {

    private UUID subscriberId;
    private Instant redeemedAt;
    private String channel;

    public RedemptionSummary() {
    }

    public RedemptionSummary(UUID subscriberId, Instant redeemedAt, String channel) {
        this.subscriberId = subscriberId;
        this.redeemedAt = redeemedAt;
        this.channel = channel;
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
}