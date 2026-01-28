package com.cpo.redemption.exception;

import com.cpo.common.exception.CpoException;

import java.util.UUID;

public class IneligibleSubscriberException extends CpoException {

    public IneligibleSubscriberException(UUID subscriberId, UUID campaignId) {
        super(
                String.format("Subscriber %s is not eligible for campaign %s",
                        subscriberId, campaignId),
                403,
                "SUBSCRIBER_INELIGIBLE"
        );
    }

    public IneligibleSubscriberException(UUID subscriberId, UUID campaignId, String reason) {
        super(
                String.format("Subscriber %s is not eligible for campaign %s: %s",
                        subscriberId, campaignId, reason),
                403,
                "SUBSCRIBER_INELIGIBLE"
        );
    }
}