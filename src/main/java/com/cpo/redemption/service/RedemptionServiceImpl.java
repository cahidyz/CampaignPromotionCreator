package com.cpo.redemption.service;

import com.cpo.campaign.exception.CampaignNotFoundException;
import com.cpo.campaign.model.entity.Campaign;
import com.cpo.campaign.model.entity.CampaignQuota;
import com.cpo.campaign.repository.CampaignRepository;
import com.cpo.eligibility.engine.EligibilityEvaluator;
import com.cpo.eligibility.model.EligibilityRule;
import com.cpo.eligibility.model.SubscriberContext;
import com.cpo.eligibility.parser.EligibilityRuleParser;
import com.cpo.redemption.exception.AlreadyRedeemedException;
import com.cpo.redemption.exception.IneligibleSubscriberException;
import com.cpo.redemption.exception.QuotaExhaustedException;
import com.cpo.redemption.model.dto.RedemptionRequest;
import com.cpo.redemption.model.dto.RedemptionResponse;
import com.cpo.redemption.model.entity.CampaignRedemption;
import com.cpo.redemption.repository.QuotaRepository;
import com.cpo.redemption.repository.RedemptionRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class RedemptionServiceImpl implements RedemptionService {

    private static final Logger log = LoggerFactory.getLogger(RedemptionServiceImpl.class);

    private final CampaignRepository campaignRepository;
    private final QuotaRepository quotaRepository;
    private final RedemptionRepository redemptionRepository;
    private final EligibilityEvaluator eligibilityEvaluator;
    private final EligibilityRuleParser ruleParser;

    public RedemptionServiceImpl(CampaignRepository campaignRepository,
                                 QuotaRepository quotaRepository,
                                 RedemptionRepository redemptionRepository,
                                 EligibilityEvaluator eligibilityEvaluator,
                                 @Qualifier("jsonBasedEligibilityRuleParser") EligibilityRuleParser ruleParser) {
        this.campaignRepository = campaignRepository;
        this.quotaRepository = quotaRepository;
        this.redemptionRepository = redemptionRepository;
        this.eligibilityEvaluator = eligibilityEvaluator;
        this.ruleParser = ruleParser;
    }

    @Override
    @Transactional
    public RedemptionResponse redeemCampaign(UUID campaignId, RedemptionRequest request) {
        log.info("Redemption attempt for campaign: {}, subscriber: {}", campaignId, request.getSubscriberId());

        Campaign campaign = campaignRepository.findById(campaignId)
                .orElseThrow(() -> new CampaignNotFoundException(campaignId));

        if (!campaign.isActiveNow()) {
            throw new IneligibleSubscriberException(
                    request.getSubscriberId(),
                    campaignId,
                    "Campaign is not active or outside time window"
            );
        }

        // Check per-subscriber quota
        Integer perSubscriberQuota = campaign.getPerSubscriberQuota();
        if (perSubscriberQuota != null) {
            long subscriberRedemptionCount = redemptionRepository.countByCampaignIdAndSubscriberId(
                    campaignId,
                    request.getSubscriberId()
            );

            if (subscriberRedemptionCount >= perSubscriberQuota) {
                throw new AlreadyRedeemedException(campaignId, request.getSubscriberId());
            }
        } else {
            // If no per-subscriber quota is set, allow only one redemption per subscriber
            boolean alreadyRedeemed = redemptionRepository.existsByCampaignIdAndSubscriberId(
                    campaignId,
                    request.getSubscriberId()
            );

            if (alreadyRedeemed) {
                throw new AlreadyRedeemedException(campaignId, request.getSubscriberId());
            }
        }

        SubscriberContext context = loadSubscriberContext(request);

        EligibilityRule eligibilityRule = parseEligibilityJson(campaign.getEligibility());

        boolean isEligible = eligibilityEvaluator.evaluate(eligibilityRule, context);

        if (!isEligible) {
            throw new IneligibleSubscriberException(request.getSubscriberId(), campaignId, "Does not meet eligibility criteria"
            );
        }

        CampaignQuota quota = quotaRepository.findByIdForUpdate(campaignId)
                .orElseThrow(() -> new CampaignNotFoundException(campaignId));

        if (!quota.decrement()) {
            throw new QuotaExhaustedException(campaignId);
        }

        quotaRepository.save(quota);

        CampaignRedemption redemption = new CampaignRedemption(
                campaignId,
                request.getSubscriberId(),
                request.getChannel()
        );

        CampaignRedemption saved = redemptionRepository.save(redemption);

        log.info("Campaign redeemed successfully. Campaign: {}, Subscriber: {}, Redemption ID: {}",
                campaignId, request.getSubscriberId(), saved.getId());

        return new RedemptionResponse(
                saved.getId(),
                saved.getCampaignId(),
                saved.getSubscriberId(),
                saved.getRedeemedAt(),
                "Campaign redeemed successfully"
        );
    }

    private SubscriberContext loadSubscriberContext(RedemptionRequest request) {
        SubscriberContext context = new SubscriberContext();

        if (request.getSubscriberAttributes() != null) {
            request.getSubscriberAttributes().forEach(context::put);
        }

        return context;
    }

    private EligibilityRule parseEligibilityJson(String eligibilityJson) {
        return ruleParser.parse(eligibilityJson);
    }
}