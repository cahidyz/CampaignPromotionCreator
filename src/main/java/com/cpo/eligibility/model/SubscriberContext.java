package com.cpo.eligibility.model;

import java.util.HashMap;
import java.util.Map;

public class SubscriberContext {

    private final Map<String, Object> attributes;

    public SubscriberContext() {
        this.attributes = new HashMap<>();
    }

    public void put(String attributeName, Object value) {
        attributes.put(attributeName, value);
    }

    public Object get(String attributeName) {
        return attributes.get(attributeName);
    }

    public boolean hasAttributeName(String attributeName) {
        return attributes.containsKey(attributeName);
    }

    public Map<String, Object> getAll() {
        return new HashMap<>(attributes);
    }
}