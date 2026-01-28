package com.cpo.campaign.exception;

import com.cpo.common.exception.CpoException;

import java.util.UUID;

public class CampaignNotFoundException extends CpoException {

    public CampaignNotFoundException(UUID campaignId) {
        super(
                "Campaign not found: " + campaignId,
                404,
                "CAMPAIGN_NOT_FOUND"
        );
    }
}