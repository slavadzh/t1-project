package org.example.accountprocessing.dto;

import java.math.BigDecimal;

public class ClientProductEvent {
    private Long clientId;
    private Long productId;
    private BigDecimal initialBalance;

    public Boolean getRecalc() {
        return isRecalc;
    }

    public void setRecalc(Boolean recalc) {
        isRecalc = recalc;
    }

    public BigDecimal getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(Double interestRate) {
        this.interestRate = BigDecimal.valueOf(interestRate);
    }

    public BigDecimal getInitialBalance() {
        return initialBalance;
    }

    public void setInitialBalance(BigDecimal initialBalance) {
        this.initialBalance = initialBalance;
    }

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public Long getClientId() {
        return clientId;
    }

    public void setClientId(Long clientId) {
        this.clientId = clientId;
    }

    private BigDecimal interestRate;
    private Boolean isRecalc;
}

