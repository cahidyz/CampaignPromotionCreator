package com.cpo.eligibility.model;

import java.util.Collection;
import java.util.Objects;

public enum Operator {

    EQUAL("=") {
        @Override
        public boolean evaluate(Object actual, Object expected) {
            return Objects.equals(actual, expected);
        }
    },

    NOT_EQUAL("!=") {
        @Override
        public boolean evaluate(Object actual, Object expected) {
            return !Objects.equals(actual, expected);
        }
    },

    GREATER_THAN(">") {
        @Override
        public boolean evaluate(Object actual, Object expected) {
            return compareValues(actual, expected) > 0;
        }
    },


    GREATER_THAN_OR_EQUAL(">=") {
        @Override
        public boolean evaluate(Object actual, Object expected) {
            return compareValues(actual, expected) >= 0;
        }
    },

    LESS_THAN("<") {
        @Override
        public boolean evaluate(Object actual, Object expected) {
            return compareValues(actual, expected) < 0;
        }
    },

    LESS_THAN_OR_EQUAL("<=") {
        @Override
        public boolean evaluate(Object actual, Object expected) {
            return compareValues(actual, expected) <= 0;
        }
    },

    IN("IN") {
        @Override
        public boolean evaluate(Object actual, Object expected) {
            if (!(expected instanceof Collection<?> bag)) {
                throw new IllegalArgumentException("The IN operator needs a Collection, but got: " +
                        (expected == null ? "null" : expected.getClass().getName()));
            }

            return bag.contains(actual);
        }
    },

    NOT_IN("NOT_IN") {
        @Override
        public boolean evaluate(Object actual, Object expected) {
            if (!(expected instanceof Collection<?> bag)) {
                throw new IllegalArgumentException("NOT_IN operator requires a Collection, but got: " +
                        (expected == null ? "null" : expected.getClass().getName()));
            }

            return !bag.contains(actual);
        }
    };

    private final String symbol;

    Operator(String symbol) {
        this.symbol = symbol;
    }

    public abstract boolean evaluate(Object actual, Object expected);

    public String getSymbol() {
        return symbol;
    }

    private static int compareValues(Object actual, Object expected) {
        if (actual == null || expected == null) {
            throw new IllegalArgumentException(
                    "Can't perform numerical comparison with null values"
            );
        }

        if (actual instanceof Number && expected instanceof Number) {
            double actualDouble = ((Number) actual).doubleValue();
            double expectedDouble = ((Number) expected).doubleValue();
            return Double.compare(actualDouble, expectedDouble);
        }

        if (actual instanceof Comparable && expected instanceof Comparable) {
            try {
                return ((Comparable) actual).compareTo(expected);
            } catch (ClassCastException e) {
                throw new IllegalArgumentException(
                        String.format("Cannot compare %s with %s",
                                actual.getClass().getName(),
                                expected.getClass().getName())
                );
            }
        }

        throw new IllegalArgumentException(
                String.format("Values must be Comparable for numerical comparison. Got: %s and %s",
                        actual.getClass().getName(),
                        expected.getClass().getName())
        );
    }

    public static Operator fromSymbol(String symbol) {
        for (Operator operator : values()) {
            if (operator.symbol.equals(symbol)) {
                return operator;
            }
        }
        throw new IllegalArgumentException("Unknown operator symbol: " + symbol);
    }

    @Override
    public String toString() {
        return symbol;
    }
}