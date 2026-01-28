package com.cpo.campaign.mapper;

import com.cpo.campaign.model.dto.CampaignCreateRequest;
import com.cpo.campaign.model.dto.CampaignResponse;
import com.cpo.campaign.model.entity.Campaign;
import com.cpo.campaign.model.entity.CampaignStatus;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

import java.time.Instant;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, imports = {CampaignStatus.class, Instant.class})
public interface CampaignMapper {

    @Mapping(target = "status", expression = "java(CampaignStatus.DRAFT)")
    @Mapping(target = "createdAt", expression = "java(Instant.now())")
    @Mapping(target = "updatedAt", expression = "java(Instant.now())")
    @Mapping(target = "id", ignore = true)
    Campaign toEntity(CampaignCreateRequest request);

    CampaignResponse toResponse(Campaign campaign);
}