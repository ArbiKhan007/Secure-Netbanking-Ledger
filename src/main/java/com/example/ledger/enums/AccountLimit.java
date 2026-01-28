package com.example.ledger.enums;

import lombok.Getter;

@Getter
public enum AccountLimit {
    REGULAR_SAVINGS(100000.0),
    SPECIAL_GOLD_SAVINGS(500000.0),
    SPECIAL_MAX_SAVINGS(1000000.0);

    private final double limit;

    AccountLimit(double limit) {
        this.limit = limit;
    }
}
