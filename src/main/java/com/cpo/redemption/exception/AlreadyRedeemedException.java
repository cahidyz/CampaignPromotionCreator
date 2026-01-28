package com.cpo.redemption.exception;

import com.cpo.common.exception.CpoException;

import java.util.UUID;

public class AlreadyRedeemedException extends CpoException {

    public AlreadyRedeemedException(UUID campaignId, UUID subscriberId) {
        super(
                String.format("Subscriber %s has already redeemed campaign %s",
                        subscriberId, campaignId),
                409,
                "ALREADY_REDEEMED"
        );
    }
}