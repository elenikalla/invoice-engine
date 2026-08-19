package com.alfaveto.model;

import jakarta.persistence.*;
import org.hibernate.annotations.TenantId;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "invoices")
public class InvoiceEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "invoice_number", nullable = false, unique = true, length = 50)
    private String invoiceNumber;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id")
    private CustomerEntity customer;
    @TenantId
    @Column(name = "shop_id", nullable = false)
    private String shopId;

    @Column(name = "issue_date", nullable = false)
    private OffsetDateTime issueDate;

    @Column(name = "total_net_value", nullable = false, precision = 12, scale = 2)
    private BigDecimal totalNetValue;

    @Column(name = "total_vat", nullable = false, precision = 12, scale = 2)
    private BigDecimal totalVat;

    @Column(name = "total_gross_value", nullable = false, precision = 12, scale = 2)
    private BigDecimal totalGrossValue;

    @Column(name = "status", nullable = false, length = 30)
    private String status = "DRAFT";

    @OneToMany(mappedBy = "invoice", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<InvoiceItemEntity> items = new ArrayList<>();

    @Column(name = "created_at", updatable = false)
    private OffsetDateTime createdAt;

    public InvoiceEntity() {}

    // Helper method for bidirectional mapping
    public void addItem(InvoiceItemEntity item) {
        items.add(item);
        item.setInvoice(this);
    }

    // Getters and Setters
    public String getShopId(){
        return shopId;
    }
    public void setShopId(String shopId){
        this.shopId=shopId;
    }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getInvoiceNumber() { return invoiceNumber; }
    public void setInvoiceNumber(String invoiceNumber) { this.invoiceNumber = invoiceNumber; }
    public CustomerEntity getCustomer() { return customer; }
    public void setCustomer(CustomerEntity customer) { this.customer = customer; }
    public OffsetDateTime getIssueDate() { return issueDate; }
    public void setIssueDate(OffsetDateTime issueDate) { this.issueDate = issueDate; }
    public BigDecimal getTotalNetValue() { return totalNetValue; }
    public void setTotalNetValue(BigDecimal totalNetValue) { this.totalNetValue = totalNetValue; }
    public BigDecimal getTotalVat() { return totalVat; }
    public void setTotalVat(BigDecimal totalVat) { this.totalVat = totalVat; }
    public BigDecimal getTotalGrossValue() { return totalGrossValue; }
    public void setTotalGrossValue(BigDecimal totalGrossValue) { this.totalGrossValue = totalGrossValue; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public List<InvoiceItemEntity> getItems() { return items; }
    public void setItems(List<InvoiceItemEntity> items) { this.items = items; }
    public OffsetDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(OffsetDateTime createdAt) { this.createdAt = createdAt; }
}