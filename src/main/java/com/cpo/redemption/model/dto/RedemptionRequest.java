package com.cpo.redemption.model.dto;

import jakarta.validation.constraints.NotNull;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class RedemptionRequest {

    @NotNull(message = "Subscriber ID is required")
    private UUID subscriberId;

    private String channel;

    private Map<String, Object> subscriberAttributes;


    public RedemptionRequest() {
        this.subscriberAttributes = new HashMap<>();
    }

    public RedemptionRequest(UUID subscriberId, String channel) {
        this.subscriberId = subscriberId;
        this.channel = channel;
        this.subscriberAttributes = new HashMap<>();
    }

    public RedemptionRequest(UUID subscriberId, String channel, Map<String, Object> subscriberAttributes) {
        this.subscriberId = subscriberId;
        this.channel = channel;
        this.subscriberAttributes = subscriberAttributes != null ? subscriberAttributes : new HashMap<>();
    }


    public UUID getSubscriberId() {
        return subscriberId;
    }

    public void setSubscriberId(UUID subscriberId) {
        this.subscriberId = subscriberId;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public Map<String, Object> getSubscriberAttributes() {
        return subscriberAttributes;
    }

    public void setSubscriberAttributes(Map<String, Object> subscriberAttributes) {
        this.subscriberAttributes = subscriberAttributes;
    }
}