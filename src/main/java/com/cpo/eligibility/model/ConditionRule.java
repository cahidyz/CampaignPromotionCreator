package com.cpo.eligibility.model;

public record ConditionRule(String attribute, Operator operator, Object value) implements EligibilityRule {}