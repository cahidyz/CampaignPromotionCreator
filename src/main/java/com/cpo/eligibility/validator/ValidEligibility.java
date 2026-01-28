package com.cpo.eligibility.validator;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidEligibility {

    String message() default "Invalid eligibility expression";

    Class<?>[] groups() default {};

    Class<?>[] payload() default {};
}