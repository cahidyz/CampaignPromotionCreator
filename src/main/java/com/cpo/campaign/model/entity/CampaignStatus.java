package com.cpo.campaign.model.entity;

import java.util.Set;
public enum CampaignStatus {
    DRAFT,
    ACTIVE,
    PAUSED,
    CANCELLED,
    EXPIRED;

    public boolean canTransition(CampaignStatus status) {
        return getAllowedTransitions().contains(status);
    }

    public void validateTransition(CampaignStatus status) {
        if (!canTransition(status)) {
            throw new IllegalStateException(
                    String.format("Invalid status transition from %s to %s. Allowed transitions from %s: %s",
                            this, status, this, getAllowedTransitions())
            );
        }
    }

    public Set<CampaignStatus> getAllowedTransitions() {
        return switch (this) {
            case DRAFT -> Set.of(ACTIVE);
            case ACTIVE -> Set.of(PAUSED, CANCELLED);
            case PAUSED -> Set.of(ACTIVE, CANCELLED);
            case CANCELLED, EXPIRED -> Set.of();
        };
    }

        public boolean canAcceptRedemptions() {
            return this == ACTIVE;
        }

        public boolean isTerminal() {
            return getAllowedTransitions().isEmpty();
        }
}