package com.cpo.eligibility.engine;

import com.cpo.eligibility.model.*;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Component("mapBasedEligibilityRuleParser")
public class EligibilityRuleParser {

    public EligibilityRule parse(Map<String, Object> json) {
        if (json == null || json.isEmpty()) {
            throw new IllegalArgumentException("Eligibility rule cannot be null or empty");
        }

        if (json.containsKey("all")) {
            Object allObj = json.get("all");
            if (!(allObj instanceof List<?>)) {
                throw new IllegalArgumentException("'all' must be a list");
            }
            List<Map<String, Object>> subRules = (List<Map<String, Object>>) allObj;
            return parseAllRule(subRules);
        }

        if (json.containsKey("any")) {
            Object anyObj = json.get("any");
            if (!(anyObj instanceof List<?>)) {
                throw new IllegalArgumentException("'any' must be a list");
            }
            List<Map<String, Object>> subRules = (List<Map<String, Object>>) anyObj;
            return parseAnyRule(subRules);
        }

        return parseConditionRule(json);
    }

    private AllRule parseAllRule(List<Map<String, Object>> subRules) {
        if (subRules == null || subRules.isEmpty()) {
            throw new IllegalArgumentException("AllRule must contain at least one sub-rule");
        }

        List<EligibilityRule> rules = new ArrayList<>();
        for (Map<String, Object> subRule : subRules) {
            rules.add(parse(subRule)); //***
        }

        return new AllRule(rules);
    }

    private AnyRule parseAnyRule(List<Map<String, Object>> subRules) {
        if (subRules == null || subRules.isEmpty()) {
            throw new IllegalArgumentException("AnyRule must contain at least one sub-rule");
        }

        List<EligibilityRule> rules = new ArrayList<>();
        for (Map<String, Object> subRule : subRules) {
            rules.add(parse(subRule));
        }

        return new AnyRule(rules);
    }


    private ConditionRule parseConditionRule(Map<String, Object> json) {
        String attribute = (String) json.get("attribute");
        String operatorStr = (String) json.get("operator");
        Object value = json.get("value");

        if (attribute == null || attribute.trim().isEmpty()) {
            throw new IllegalArgumentException("ConditionRule must have 'attribute' field");
        }

        validateAttributeName(attribute);

        if (operatorStr == null || operatorStr.trim().isEmpty()) {
            throw new IllegalArgumentException("ConditionRule must have 'operator' field");
        }

        if (value == null) {
            throw new IllegalArgumentException("ConditionRule must have 'value' field");
        }

        Operator operator;
        try {
            operator = Operator.fromSymbol(operatorStr);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid operator: " + operatorStr);
        }

        return new ConditionRule(attribute, operator, value);
    }

    private void validateAttributeName(String attribute) {
        if (!attribute.matches("^[a-zA-Z_][a-zA-Z0-9_.]*$")) {
            throw new IllegalArgumentException(
                    "Invalid attribute name: " + attribute +
                            ". Must start with letter or underscore, contain only alphanumeric and dots"
            );
        }
    }
}