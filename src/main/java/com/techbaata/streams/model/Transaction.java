package com.techbaata.streams.model;

import java.math.BigDecimal;
import java.time.Instant;

public final class Transaction {
    private final String id;
    private final String customerId;
    private final BigDecimal amount;
    private final String status;
    private final Instant timestamp;

    public Transaction(String id, String customerId, BigDecimal amount, String status, Instant timestamp) {
        this.id = id;
        this.customerId = customerId;
        this.amount = amount;
        this.status = status;
        this.timestamp = timestamp;
    }

    public String getId() {
        return id;
    }

    public String getCustomerId() {
        return customerId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public String getStatus() {
        return status;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public boolean isSuccessful() {
        return "SUCCESS".equals(status);
    }

    @Override
    public String toString() {
        return id;
    }
}
