package com.cpo.campaign.validation;

import org.springframework.stereotype.Component;

import java.lang.reflect.Field;
import java.time.Instant;

@Component
public class CampaignWindowValidator {


    public boolean isValid(Object value) {
        if (value == null) {
            return true;
        }

        try {
            Field startField = value.getClass().getDeclaredField("startAt");
            Field endField = value.getClass().getDeclaredField("endAt");

            startField.setAccessible(true);
            endField.setAccessible(true);

            Instant startAt = (Instant) startField.get(value);
            Instant endAt = (Instant) endField.get(value);

            if (startAt == null || endAt == null) {
                return true;
            }

            return startAt.isBefore(endAt);

        } catch (NoSuchFieldException | IllegalAccessException e) {
            return false;
        }
    }
}