package com.cpo.eligibility.engine;

import com.cpo.eligibility.model.*;
import org.springframework.stereotype.Component;

@Component
public class EligibilityEvaluator {

    public boolean evaluate(EligibilityRule rule, SubscriberContext context) {

        if (rule instanceof ConditionRule condition) {
            return evaluateCondition(condition, context);

        } else if (rule instanceof AllRule allRule) {
            return evaluateAll(allRule, context);

        } else if (rule instanceof AnyRule anyRule) {
            return evaluateAny(anyRule, context);
        }

        throw new IllegalArgumentException("Unknown rule type: " + rule.getClass());
    }

    private boolean evaluateCondition(ConditionRule condition, SubscriberContext context) {
        Object actualValue = context.get(condition.attribute());

        if (actualValue == null) {
            return false;
        }

        return condition.operator().evaluate(actualValue, condition.value());
    }

    private boolean evaluateAll(AllRule allRule, SubscriberContext context) {
        for (EligibilityRule subRule : allRule.rules()) {
            if (!evaluate(subRule, context)) {
                return false;
            }
        }
        // no rules mean eligible
        return true;
    }

    private boolean evaluateAny(AnyRule anyRule, SubscriberContext context) {
        for (EligibilityRule subRule : anyRule.rules()) {
            if (evaluate(subRule, context)) {
                return true;
            }
        }

        return false;
    }
}