package com.cpo.campaign.model.dto;

import com.cpo.campaign.model.entity.CampaignStatus;

import java.time.Instant;
import java.util.UUID;

public class CampaignResponse {

    private UUID id;
    private String name;
    private String description;
    private String eligibility;
    private Instant startAt;
    private Instant endAt;
    private Integer totalQuota;
    private Integer perSubscriberQuota;
    private CampaignStatus status;
    private Instant createdAt;
    private Instant updatedAt;

    public CampaignResponse() {
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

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

    public CampaignStatus getStatus() {
        return status;
    }

    public void setStatus(CampaignStatus status) {
        this.status = status;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Instant updatedAt) {
        this.updatedAt = updatedAt;
    }
}