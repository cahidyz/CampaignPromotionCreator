package com.cpo.eligibility.model;

import java.util.List;

public record AllRule(List<EligibilityRule> rules) implements EligibilityRule {}