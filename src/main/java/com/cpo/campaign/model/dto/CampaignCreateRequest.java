package com.cpo.campaign.model.dto;

import com.cpo.campaign.validation.ValidCampaignWindow;
import com.cpo.eligibility.validator.ValidEligibility;

import java.time.Instant;


@ValidCampaignWindow
public class CampaignCreateRequest {

    private String name;

    private String description;

    @ValidEligibility
    private String eligibility;

    private Instant startAt;

    private Instant endAt;

    private Integer totalQuota;

    private Integer perSubscriberQuota;

    public CampaignCreateRequest() {
    }

    public CampaignCreateRequest(String name, String eligibility, Instant startAt,
                                 Instant endAt, Integer totalQuota, Integer perSubscriberQuota) {
        this.name = name;
        this.eligibility = eligibility;
        this.startAt = startAt;
        this.endAt = endAt;
        this.totalQuota = totalQuota;
        this.perSubscriberQuota = perSubscriberQuota;
    }

    // Getters and setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getEligibility() {
        return eligibility;
    }

    public void setEligibility(String eligibility) {
        this.eligibility = eligibility;
    }

    public Instant getStartAt() {
        return startAt;
    }

    public void setStartAt(Instant startAt) {
        this.startAt = startAt;
    }

    public Instant getEndAt() {
        return endAt;
    }

    public void setEndAt(Instant endAt) {
        this.endAt = endAt;
    }

    public Integer getTotalQuota() {
        return totalQuota;
    }

    public void setTotalQuota(Integer totalQuota) {
        this.totalQuota = totalQuota;
    }

    public Integer getPerSubscriberQuota() {
        return perSubscriberQuota;
    }

    public void setPerSubscriberQuota(Integer perSubscriberQuota) {
        this.perSubscriberQuota = perSubscriberQuota;
    }
}