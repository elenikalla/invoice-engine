package com.alfaveto.model;

import jakarta.persistence.*;
import org.hibernate.annotations.TenantId;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Entity
@Table(name = "products")
public class ProductEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "sku", nullable = false, unique = true, length = 50)
    private String sku;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "price", nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    @Column(name = "vat_category", nullable = false)
    private Integer vatCategory = 1;

    @Column(name = "created_at", updatable = false)
    private OffsetDateTime createdAt;

    @TenantId
    @Column(name = "shop_id", nullable = false)
    private String shopId;
    public ProductEntity() {}

    // Getters and Setters
    public String getShopId(){
        return shopId;
    }
    public void setShopId(String shopId){
        this.shopId=shopId;
    }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getSku() { return sku; }
    public void setSku(String sku) { this.sku = sku; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }
    public Integer getVatCategory() { return vatCategory; }
    public void setVatCategory(Integer vatCategory) { this.vatCategory = vatCategory; }
    public OffsetDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(OffsetDateTime createdAt) { this.createdAt = createdAt; }
}