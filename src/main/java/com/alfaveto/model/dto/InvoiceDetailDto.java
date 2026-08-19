package com.alfaveto.model.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

public class InvoiceDetailDto {
    @JsonProperty("lineNumber")
    private Integer lineNumber;
    @JsonProperty("netValue")
    private BigDecimal netValue;
    @JsonProperty("vatCategory")
    private Integer vatCategory;
    @JsonProperty("vatAmount")
    private BigDecimal vatAmount;
    @JsonProperty("lineTotal")
    private BigDecimal lineTotal;

    // Getters and Setters
    public Integer getLineNumber() {
        return lineNumber;
    }

    public void setLineNumber(Integer lineNumber) {
        this.lineNumber = lineNumber;
    }

    public BigDecimal getNetValue() {
        return netValue;
    }

    public void setNetValue(BigDecimal netValue) {
        this.netValue = netValue;
    }

    public Integer getVatCategory() {
        return vatCategory;
    }

    public void setVatCategory(Integer vatCategory) {
        this.vatCategory = vatCategory;
    }

    public BigDecimal getVatAmount() {
        return vatAmount;
    }

    public void setVatAmount(BigDecimal vatAmount) {
        this.vatAmount = vatAmount;
    }

    public BigDecimal getLineTotal() {
        return lineTotal;
    }

    public void setLineTotal(BigDecimal lineTotal) {
        this.lineTotal = lineTotal;
    }
}
