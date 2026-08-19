package com.alfaveto.model.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public class InvoicePayloadDto {

    @JsonProperty("issuer")
    private IssuerDto issuer;

    @JsonProperty("counterpart")
    private CounterpartDto counterpart;

    @JsonProperty("invoiceHeader")
    private InvoiceHeaderDto invoiceHeader;

    @JsonProperty("invoiceDetails")
    private List<InvoiceDetailDto> invoiceDetails;

    @JsonProperty("invoiceSummary")
    private InvoiceSummaryDto invoiceSummary;

    // Getters and Setters
    public IssuerDto getIssuer() { return issuer; }
    public void setIssuer(IssuerDto issuer) { this.issuer = issuer; }
    public CounterpartDto getCounterpart() { return counterpart; }
    public void setCounterpart(CounterpartDto counterpart) { this.counterpart = counterpart; }
    public InvoiceHeaderDto getInvoiceHeader() { return invoiceHeader; }
    public void setInvoiceHeader(InvoiceHeaderDto invoiceHeader) { this.invoiceHeader = invoiceHeader; }
    public List<InvoiceDetailDto> getInvoiceDetails() { return invoiceDetails; }
    public void setInvoiceDetails(List<InvoiceDetailDto> invoiceDetails) { this.invoiceDetails = invoiceDetails; }
    public InvoiceSummaryDto getInvoiceSummary() { return invoiceSummary; }
    public void setInvoiceSummary(InvoiceSummaryDto invoiceSummary) { this.invoiceSummary = invoiceSummary; }
}