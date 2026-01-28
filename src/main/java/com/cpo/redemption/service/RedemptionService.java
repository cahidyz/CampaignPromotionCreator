package com.cpo.redemption.service;

import com.cpo.redemption.model.dto.RedemptionRequest;
import com.cpo.redemption.model.dto.RedemptionResponse;

import java.util.UUID;

public interface RedemptionService {

    RedemptionResponse redeemCampaign(UUID campaignId, RedemptionRequest request);
}