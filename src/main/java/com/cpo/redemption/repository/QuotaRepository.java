package com.cpo.redemption.repository;

import com.cpo.campaign.model.entity.CampaignQuota;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface QuotaRepository extends JpaRepository<CampaignQuota, UUID> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT q FROM CampaignQuota q WHERE q.campaignId = :campaignId")
    Optional<CampaignQuota> findByIdForUpdate(UUID campaignId);

    boolean existsByCampaignIdAndRemainingGreaterThan(UUID campaignId, Integer minAmount);
}