package com.cpo.campaign.service;

import com.cpo.campaign.exception.CampaignNotFoundException;
import com.cpo.campaign.exception.InvalidStatusTransitionException;
import com.cpo.campaign.mapper.CampaignMapper;
import com.cpo.campaign.model.dto.CampaignCreateRequest;
import com.cpo.campaign.model.dto.CampaignResponse;
import com.cpo.campaign.model.dto.CampaignUpdateRequest;
import com.cpo.campaign.model.entity.Campaign;
import com.cpo.campaign.model.entity.CampaignQuota;
import com.cpo.campaign.model.entity.CampaignStatus;
import com.cpo.campaign.repository.CampaignRepository;
import com.cpo.redemption.repository.QuotaRepository;
import com.cpo.redemption.repository.RedemptionRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class CampaignServiceImpl implements CampaignService {

    private static final Logger log = LoggerFactory.getLogger(CampaignServiceImpl.class);

    private final CampaignRepository campaignRepository;
    private final QuotaRepository quotaRepository;
    private final RedemptionRepository redemptionRepository;
    private final CampaignMapper mapper;

    public CampaignServiceImpl(CampaignRepository campaignRepository,
                               QuotaRepository quotaRepository,
                               RedemptionRepository redemptionRepository,
                               CampaignMapper mapper) {
        this.campaignRepository = campaignRepository;
        this.quotaRepository = quotaRepository;
        this.redemptionRepository = redemptionRepository;
        this.mapper = mapper;
    }

    @Override
    @Transactional
    public CampaignResponse createCampaign(CampaignCreateRequest request) {
        log.info("Creating campaign with name: {}", request.getName());

        Campaign campaign = mapper.toEntity(request);
        Campaign saved = campaignRepository.save(campaign);

        CampaignQuota quota = new CampaignQuota(saved.getId(), saved.getTotalQuota());
        quotaRepository.save(quota);

        log.info("Campaign created successfully with id: {}", saved.getId());
        return mapper.toResponse(saved);
    }

    @Override
    public CampaignResponse getCampaign(UUID id) {
        Campaign campaign = campaignRepository.findById(id)
                .orElseThrow(() -> new CampaignNotFoundException(id));

        return mapper.toResponse(campaign);
    }

    @Override
    public List<CampaignResponse> getAllCampaigns() {
        return campaignRepository.findAll().stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    public List<CampaignResponse> getCampaignsByStatus(CampaignStatus status) {
        return campaignRepository.findByStatus(status).stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    public CampaignResponse updateCampaign(UUID id, CampaignUpdateRequest request) {
        Campaign campaign = campaignRepository.findById(id)
                .orElseThrow(() -> new CampaignNotFoundException(id));

        if (request.getName() != null) {
            campaign.setName(request.getName());
        }

        if (request.getDescription() != null) {
            campaign.setDescription(request.getDescription());
        }

        if (request.getStatus() != null) {
            campaign.updateStatus(request.getStatus());
        }

        Campaign updated = campaignRepository.save(campaign);
        return mapper.toResponse(updated);
    }

    @Override
    public CampaignResponse updateStatus(UUID id, CampaignStatus newStatus) {
        Campaign campaign = campaignRepository.findById(id)
                .orElseThrow(() -> new CampaignNotFoundException(id));

        try {
            campaign.updateStatus(newStatus);
        } catch (IllegalStateException e) {
            throw new InvalidStatusTransitionException(campaign.getStatus(), newStatus);
        }

        Campaign updated = campaignRepository.save(campaign);
        return mapper.toResponse(updated);
    }

    @Override
    @Transactional
    public void deleteCampaign(UUID id) {
        Campaign campaign = campaignRepository.findById(id)
                .orElseThrow(() -> new CampaignNotFoundException(id));

        redemptionRepository.deleteByCampaignId(id);
        quotaRepository.deleteById(id);
        campaignRepository.delete(campaign);
    }
}