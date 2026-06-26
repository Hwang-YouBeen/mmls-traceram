package com.mmls.product.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Getter
@Entity
@Table(name = "products")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "product_id")
    private Long id;

    @Column(name = "product_code", nullable = false, unique = true, length = 50)
    private String productCode;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(name = "memory_type", nullable = false, length = 50)
    private String memoryType;

    @Column(name = "capacity_gb", nullable = false)
    private Integer capacityGb;

    @Column(name = "speed_mhz", nullable = false)
    private Integer speedMhz;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private ProductStatus status;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Builder
    private Product(String productCode, String name, String memoryType, Integer capacityGb, Integer speedMhz) {
        this.productCode = productCode;
        this.name = name;
        this.memoryType = memoryType;
        this.capacityGb = capacityGb;
        this.speedMhz = speedMhz;
        this.status = ProductStatus.ACTIVE;
    }

    @PrePersist
    void prePersist() {
        this.createdAt = LocalDateTime.now();
    }

    public void update(String productCode, String name, String memoryType, Integer capacityGb, Integer speedMhz) {
        if (productCode != null) {
            this.productCode = productCode;
        }
        if (name != null) {
            this.name = name;
        }
        if (memoryType != null) {
            this.memoryType = memoryType;
        }
        if (capacityGb != null) {
            this.capacityGb = capacityGb;
        }
        if (speedMhz != null) {
            this.speedMhz = speedMhz;
        }
    }
}
