package com.cpo.eligibility.validator;

import com.cpo.eligibility.engine.EligibilityRuleParser;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class EligibilityExpressionValidator {

    private final EligibilityRuleParser parser;
    private final ObjectMapper objectMapper;

    public EligibilityExpressionValidator(@Qualifier("mapBasedEligibilityRuleParser") EligibilityRuleParser parser,
                                         ObjectMapper objectMapper) {
        this.parser = parser;
        this.objectMapper = objectMapper;
    }

    public boolean isValid(String eligibilityJson) {
        if (eligibilityJson == null || eligibilityJson.trim().isEmpty()) {
            return false;
        }

        try {
            Map<String, Object> json = parseJson(eligibilityJson);
            parser.parse(json);
            return true;

        } catch (Exception e) {
            return false;
        }
    }

    public String getErrorMessage(String eligibilityJson) {
        if (eligibilityJson == null || eligibilityJson.trim().isEmpty()) {
            return "Eligibility JSON cannot be null or empty";
        }

        try {
            Map<String, Object> json = parseJson(eligibilityJson);
            parser.parse(json);
            return null;

        } catch (Exception e) {
            return "Invalid eligibility expression: " + e.getMessage();
        }
    }

    private Map<String, Object> parseJson(String json) {
        try {
            return objectMapper.readValue(json, new TypeReference<Map<String, Object>>() {});
        } catch (Exception e) {
            throw new IllegalArgumentException("Invalid JSON format: " + e.getMessage(), e);
        }
    }
}