package com.cpo.eligibility.model;

import java.util.List;

public record AnyRule(List<EligibilityRule> rules) implements EligibilityRule {}