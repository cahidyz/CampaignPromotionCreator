package com.cpo.redemption.exception;

import com.cpo.common.exception.CpoException;

import java.util.UUID;

public class QuotaExhaustedException extends CpoException {

    public QuotaExhaustedException(UUID campaignId) {
        super(
                "Campaign quota exhausted: " + campaignId,
                409,
                "QUOTA_EXHAUSTED"
        );
    }
}