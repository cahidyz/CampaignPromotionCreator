package com.cpo.campaign.validation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidCampaignWindow {

    String message() default "Campaign start date must be before end date";

    Class<?>[] groups() default {};

    Class<?>[] payload() default {};
}