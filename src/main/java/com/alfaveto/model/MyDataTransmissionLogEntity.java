package com.alfaveto.model;

import jakarta.persistence.*;
import org.hibernate.annotations.TenantId;

import java.time.OffsetDateTime;

@Entity
@Table(name = "mydata_transmission_logs")
public class MyDataTransmissionLogEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "invoice_id", nullable = false)
    private InvoiceEntity invoice;

    @Column(name = "request_payload", columnDefinition = "TEXT")
    private String requestPayload;

    @Column(name = "response_payload", columnDefinition = "TEXT")
    private String responsePayload;

    @Column(name = "mydata_mark", length = 50)
    private String myDataMark; // The ΜΑΡΚ returned by AADE

    @Column(name = "mydata_uid", length = 100)
    private String myDataUid;

    @Column(name = "status", nullable = false, length = 30)
    private String status;

    @Column(name = "created_at", updatable = false)
    private OffsetDateTime createdAt;

    @TenantId
    @Column(name = "shop_id", nullable = false)
    private String shopId;

    public MyDataTransmissionLogEntity() {}

    // Getters and Setters
    public String getShopId(){
        return shopId;
    }
    public void setShopId(String shopId){
        this.shopId=shopId;
    }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public InvoiceEntity getInvoice() { return invoice; }
    public void setInvoice(InvoiceEntity invoice) { this.invoice = invoice; }
    public String getRequestPayload() { return requestPayload; }
    public void setRequestPayload(String requestPayload) { this.requestPayload = requestPayload; }
    public String getResponsePayload() { return responsePayload; }
    public void setResponsePayload(String responsePayload) { this.responsePayload = responsePayload; }
    public String getMyDataMark() { return myDataMark; }
    public void setMyDataMark(String myDataMark) { this.myDataMark = myDataMark; }
    public String getMyDataUid() { return myDataUid; }
    public void setMyDataUid(String myDataUid) { this.myDataUid = myDataUid; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public OffsetDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(OffsetDateTime createdAt) { this.createdAt = createdAt; }
}