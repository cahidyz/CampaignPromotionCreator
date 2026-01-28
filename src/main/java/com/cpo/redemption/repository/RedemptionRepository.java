package com.cpo.redemption.repository;

import com.cpo.redemption.model.entity.CampaignRedemption;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Repository
public interface RedemptionRepository extends JpaRepository<CampaignRedemption, UUID> {

    boolean existsByCampaignIdAndSubscriberId(UUID campaignId, UUID subscriberId);

    long countByCampaignIdAndSubscriberId(UUID campaignId, UUID subscriberId);

    List<CampaignRedemption> findByCampaignId(UUID campaignId);

    long countByCampaignId(UUID campaignId);

    List<CampaignRedemption> findByCampaignIdAndRedeemedAtBetween(
            UUID campaignId, Instant startDate, Instant endDate
    );

    List<CampaignRedemption> findBySubscriberId(UUID subscriberId);

    void deleteByCampaignId(UUID campaignId);
}