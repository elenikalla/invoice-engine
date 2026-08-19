package com.alfaveto.model.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

public class InvoiceSummaryDto {
    @JsonProperty("totalNetValue")
    private BigDecimal totalNetValue;
    @JsonProperty("totalVatAmount")
    private BigDecimal totalVatAmount;
    @JsonProperty("totalGrossValue")
    private BigDecimal totalGrossValue;

    // Getters and Setters
    public BigDecimal getTotalNetValue() {
        return totalNetValue;
    }

    public void setTotalNetValue(BigDecimal totalNetValue) {
        this.totalNetValue = totalNetValue;
    }

    public BigDecimal getTotalVatAmount() {
        return totalVatAmount;
    }

    public void setTotalVatAmount(BigDecimal totalVatAmount) {
        this.totalVatAmount = totalVatAmount;
    }

    public BigDecimal getTotalGrossValue() {
        return totalGrossValue;
    }

    public void setTotalGrossValue(BigDecimal totalGrossValue) {
        this.totalGrossValue = totalGrossValue;
    }
}
