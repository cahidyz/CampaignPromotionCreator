package com.cpo.campaign.repository;

import com.cpo.campaign.model.entity.Campaign;
import com.cpo.campaign.model.entity.CampaignStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Repository
public interface CampaignRepository extends JpaRepository<Campaign, UUID> {

    List<Campaign> findByStatus(CampaignStatus status);

    List<Campaign> findByStatusAndStartAtBeforeAndEndAtAfter(
            CampaignStatus status, Instant endTime, Instant startTime
    );

    boolean existsByName(String name);

    long countByStatus(CampaignStatus status);
}