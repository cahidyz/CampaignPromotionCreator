package com.cpo.campaign.model.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "campaign")
public class Campaign {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private String name;

    private String description;

    @Column(nullable = false, columnDefinition = "JSONB")
    @JdbcTypeCode(SqlTypes.JSON)
    private String eligibility;

    // PhysicalNamingStrategy -> changes camel case to snake case
    @Column(name = "start_at", nullable = false)
    private Instant startAt;

    @Column(name = "end_at", nullable = false)
    private Instant endAt;

    @Column(name = "total_quota", nullable = false)
    private Integer totalQuota;

    @Column(name = "per_subscriber_quota")
    private Integer perSubscriberQuota;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CampaignStatus status;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    public Campaign() {
    }

    public Campaign(String name, String eligibility, Instant startAt, Instant endAt,
                    Integer totalQuota, Integer perSubscriberQuota) {
        this.id = UUID.randomUUID();
        this.name = name;
        this.eligibility = eligibility;
        this.startAt = startAt;
        this.endAt = endAt;
        this.totalQuota = totalQuota;
        this.perSubscriberQuota = perSubscriberQuota;
        this.status = CampaignStatus.DRAFT;
        this.createdAt = Instant.now();
        this.updatedAt = Instant.now();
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

    public boolean isActiveNow() {
        if (status != CampaignStatus.ACTIVE) {
            return false;
        }

        Instant now = Instant.now();
        return !now.isBefore(startAt) && !now.isAfter(endAt);
    }

    public boolean isExpired() {
        return Instant.now().isAfter(endAt);
    }

    public void updateStatus(CampaignStatus newStatus) {
        this.status.validateTransition(newStatus);
        this.status = newStatus;
        this.updatedAt = Instant.now();
    }
}