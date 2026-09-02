package com.zest.product.entity;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "product",
       indexes = {
           @Index(name = "idx_product_name", columnList = "product_name"),
           @Index(name = "idx_product_created_on", columnList = "created_on")
       })
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "product_name", nullable = false, length = 255)
    private String productName;

    @Column(name = "created_by", nullable = false, length = 100)
    private String createdBy;

    @Column(name = "created_on", nullable = false)
    private Instant createdOn;

    @Column(name = "modified_by", length = 100)
    private String modifiedBy;

    @Column(name = "modified_on")
    private Instant modifiedOn;

    public Long getId() { return id; }
    public String getProductName() { return productName; }
    public String getCreatedBy() { return createdBy; }
    public Instant getCreatedOn() { return createdOn; }
    public String getModifiedBy() { return modifiedBy; }
    public Instant getModifiedOn() { return modifiedOn; }
    public void setId(Long id) { this.id = id; }
    public void setProductName(String productName) { this.productName = productName; }
    public void setCreatedBy(String createdBy) { this.createdBy = createdBy; }
    public void setCreatedOn(Instant createdOn) { this.createdOn = createdOn; }
    public void setModifiedBy(String modifiedBy) { this.modifiedBy = modifiedBy; }
    public void setModifiedOn(Instant modifiedOn) { this.modifiedOn = modifiedOn; }
}
