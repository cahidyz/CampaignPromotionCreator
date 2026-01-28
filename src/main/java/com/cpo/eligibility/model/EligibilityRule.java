package com.cpo.eligibility.model;

public sealed interface EligibilityRule
        permits AllRule, AnyRule, ConditionRule {
}