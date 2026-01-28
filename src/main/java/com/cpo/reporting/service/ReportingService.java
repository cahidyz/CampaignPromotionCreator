package com.cpo.reporting.service;

import com.cpo.campaign.exception.CampaignNotFoundException;
import com.cpo.campaign.model.entity.Campaign;
import com.cpo.campaign.repository.CampaignRepository;
import com.cpo.redemption.model.entity.CampaignRedemption;
import com.cpo.redemption.repository.QuotaRepository;
import com.cpo.redemption.repository.RedemptionRepository;
import com.cpo.reporting.dto.CampaignReportResponse;
import com.cpo.reporting.dto.RedemptionSummary;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class ReportingService {

    private final CampaignRepository campaignRepository;
    private final RedemptionRepository redemptionRepository;
    private final QuotaRepository quotaRepository;

    public ReportingService(CampaignRepository campaignRepository,
                            RedemptionRepository redemptionRepository,
                            QuotaRepository quotaRepository) {
        this.campaignRepository = campaignRepository;
        this.redemptionRepository = redemptionRepository;
        this.quotaRepository = quotaRepository;
    }

    public CampaignReportResponse getCampaignReport(UUID campaignId) {

        Campaign campaign = campaignRepository.findById(campaignId)
                .orElseThrow(() -> new CampaignNotFoundException(campaignId));


        long totalRedemptions = redemptionRepository.countByCampaignId(campaignId);


        Integer remainingQuota = quotaRepository.findById(campaignId)
                .map(q -> q.getRemaining())
                .orElse(0);


        List<CampaignRedemption> redemptions = redemptionRepository.findByCampaignId(campaignId);

        List<RedemptionSummary> summaries = redemptions.stream()
                .map(r -> new RedemptionSummary(
                        r.getSubscriberId(),
                        r.getRedeemedAt(),
                        r.getChannel()
                ))
                .toList();

        return new CampaignReportResponse(
                campaignId,
                campaign.getName(),
                totalRedemptions,
                remainingQuota,
                summaries
        );
    }
}