package com.alfaveto.model;

import jakarta.persistence.*;
import org.hibernate.annotations.TenantId;

import java.time.OffsetDateTime;

@Entity
@Table(name = "customers")
public class CustomerEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @TenantId
    @Column(name = "shop_id", nullable = false)
    private String shopId;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "vat_number", unique = true, length = 20)
    private String vatNumber;

    @Column(name = "tax_office", length = 100)
    private String taxOffice;

    @Column(name = "address", length = 255)
    private String address;

    @Column(name = "created_at", updatable = false)
    private OffsetDateTime createdAt;

    // Constructors
    public CustomerEntity() {
    }

    public CustomerEntity(String name, String vatNumber, String taxOffice, String address) {
        this.name = name;
        this.vatNumber = vatNumber;
        this.taxOffice = taxOffice;
        this.address = address;
    }
    public String getShopId(){
        return shopId;
    }
    public void setShopId(String shopId){
        this.shopId=shopId;
    }
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getVatNumber() {
        return vatNumber;
    }

    public void setVatNumber(String vatNumber) {
        this.vatNumber = vatNumber;
    }

    public String getTaxOffice() {
        return taxOffice;
    }

    public void setTaxOffice(String taxOffice) {
        this.taxOffice = taxOffice;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(OffsetDateTime createdAt) {
        this.createdAt = createdAt;
    }
}