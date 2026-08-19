package com.alfaveto.model.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class InvoiceHeaderDto {
    @JsonProperty("series")
    private String series = "1";
    @JsonProperty("aa")
    private String aa; // Invoice sequence number
    @JsonProperty("issueDate")
    private String issueDate; // Format: YYYY-MM-DD
    @JsonProperty("invoiceType")
    private String invoiceType = "1.1"; // e.g., 1.1 Sales Invoice (B2B)
    @JsonProperty("currency")
    private String currency = "EUR";

    // Getters and Setters
    public String getSeries() {
        return series;
    }

    public void setSeries(String series) {
        this.series = series;
    }

    public String getAa() {
        return aa;
    }

    public void setAa(String aa) {
        this.aa = aa;
    }

    public String getIssueDate() {
        return issueDate;
    }

    public void setIssueDate(String issueDate) {
        this.issueDate = issueDate;
    }

    public String getInvoiceType() {
        return invoiceType;
    }

    public void setInvoiceType(String invoiceType) {
        this.invoiceType = invoiceType;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }
}
