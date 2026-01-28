package com.cpo.reporting.dto;

import java.util.List;
import java.util.UUID;


public class CampaignReportResponse {

    private UUID campaignId;
    private String campaignName;
    private Long totalRedemptions;
    private Integer remainingQuota;
    private List<RedemptionSummary> items;

    public CampaignReportResponse() {
    }

    public CampaignReportResponse(UUID campaignId, String campaignName,
                                  Long totalRedemptions, Integer remainingQuota,
                                  List<RedemptionSummary> items) {
        this.campaignId = campaignId;
        this.campaignName = campaignName;
        this.totalRedemptions = totalRedemptions;
        this.remainingQuota = remainingQuota;
        this.items = items;
    }

    public UUID getCampaignId() {
        return campaignId;
    }

    public void setCampaignId(UUID campaignId) {
        this.campaignId = campaignId;
    }

    public String getCampaignName() {
        return campaignName;
    }

    public void setCampaignName(String campaignName) {
        this.campaignName = campaignName;
    }

    public Long getTotalRedemptions() {
        return totalRedemptions;
    }

    public void setTotalRedemptions(Long totalRedemptions) {
        this.totalRedemptions = totalRedemptions;
    }

    public Integer getRemainingQuota() {
        return remainingQuota;
    }

    public void setRemainingQuota(Integer remainingQuota) {
        this.remainingQuota = remainingQuota;
    }

    public List<RedemptionSummary> getItems() {
        return items;
    }

    public void setItems(List<RedemptionSummary> items) {
        this.items = items;
    }
}