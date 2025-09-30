package org.example.accountprocessing.dto;

import java.math.BigDecimal;
import java.util.UUID;

public class ClientPaymentEvent {
    private UUID paymentId;
    private Long accountId;
    private BigDecimal amount;

    public UUID getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(UUID paymentId) {
        this.paymentId = paymentId;
    }

    public Long getAccountId() {
        return accountId;
    }

    public void setAccountId(Long accountId) {
        this.accountId = accountId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }
}

