package com.cpo.campaign.service;

import com.cpo.campaign.model.dto.CampaignCreateRequest;
import com.cpo.campaign.model.dto.CampaignResponse;
import com.cpo.campaign.model.dto.CampaignUpdateRequest;
import com.cpo.campaign.model.entity.CampaignStatus;

import java.util.List;
import java.util.UUID;

public interface CampaignService {

    CampaignResponse createCampaign(CampaignCreateRequest request);

    CampaignResponse getCampaign(UUID id);

    List<CampaignResponse> getAllCampaigns();

    List<CampaignResponse> getCampaignsByStatus(CampaignStatus status);


    CampaignResponse updateCampaign(UUID id, CampaignUpdateRequest request);


    CampaignResponse updateStatus(UUID id, CampaignStatus newStatus);

    void deleteCampaign(UUID id);
}