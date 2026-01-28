package com.cpo.campaign.exception;

import com.cpo.campaign.model.entity.CampaignStatus;
import com.cpo.common.exception.CpoException;

public class InvalidStatusTransitionException extends CpoException {

    public InvalidStatusTransitionException(CampaignStatus from, CampaignStatus to) {
        super(
                String.format("Cannot transition campaign from %s to %s", from, to),
                400,
                "INVALID_STATUS_TRANSITION"
        );
    }
}