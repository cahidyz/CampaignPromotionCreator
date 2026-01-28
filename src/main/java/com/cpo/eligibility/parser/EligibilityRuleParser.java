package com.cpo.eligibility.parser;

import com.cpo.eligibility.model.*;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Component("jsonBasedEligibilityRuleParser")
public class EligibilityRuleParser {

    private final ObjectMapper objectMapper;

    public EligibilityRuleParser(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    public EligibilityRule parse(String json) {
        try {
            Map<String, Object> ruleMap = objectMapper.readValue(json, new TypeReference<Map<String, Object>>() {});
            return parseRule(ruleMap);
        } catch (Exception e) {
            throw new IllegalArgumentException("Invalid eligibility JSON: " + e.getMessage(), e);
        }
    }

    private EligibilityRule parseRule(Map<String, Object> ruleMap) {
        String type = (String) ruleMap.get("type");

        if (type == null) {
            throw new IllegalArgumentException("Rule type is required");
        }

        return switch (type.toLowerCase()) {
            case "condition" -> parseConditionRule(ruleMap);
            case "all" -> parseAllRule(ruleMap);
            case "any" -> parseAnyRule(ruleMap);
            default -> throw new IllegalArgumentException("Unknown rule type: " + type);
        };
    }

    private ConditionRule parseConditionRule(Map<String, Object> ruleMap) {
        String attribute = (String) ruleMap.get("attribute");
        String operatorSymbol = (String) ruleMap.get("operator");
        Object value = ruleMap.get("value");

        if (attribute == null || operatorSymbol == null || value == null) {
            throw new IllegalArgumentException("ConditionRule requires attribute, operator, and value");
        }

        Operator operator = Operator.fromSymbol(operatorSymbol);

        return new ConditionRule(attribute, operator, value);
    }

    private AllRule parseAllRule(Map<String, Object> ruleMap) {
        Object rulesObj = ruleMap.get("rules");

        if (!(rulesObj instanceof List<?>)) {
            throw new IllegalArgumentException("'rules' must be a list for AllRule");
        }

        List<?> rulesData = (List<?>) rulesObj;

        if (rulesData.isEmpty()) {
            throw new IllegalArgumentException("AllRule requires at least one rule");
        }

        List<EligibilityRule> rules = new ArrayList<>();
        for (Object ruleData : rulesData) {
            if (ruleData instanceof Map) {
                rules.add(parseRule((Map<String, Object>) ruleData));
            } else {
                throw new IllegalArgumentException("Each rule in 'rules' must be a map/object");
            }
        }

        return new AllRule(rules);
    }

    private AnyRule parseAnyRule(Map<String, Object> ruleMap) {
        Object rulesObj = ruleMap.get("rules");

        if (!(rulesObj instanceof List<?>)) {
            throw new IllegalArgumentException("'rules' must be a list for AnyRule");
        }

        List<?> rulesData = (List<?>) rulesObj;

        if (rulesData.isEmpty()) {
            throw new IllegalArgumentException("AnyRule requires at least one rule");
        }

        List<EligibilityRule> rules = new ArrayList<>();
        for (Object ruleData : rulesData) {
            if (ruleData instanceof Map) {
                rules.add(parseRule((Map<String, Object>) ruleData));
            } else {
                throw new IllegalArgumentException("Each rule in 'rules' must be a map/object");
            }
        }

        return new AnyRule(rules);
    }
}
