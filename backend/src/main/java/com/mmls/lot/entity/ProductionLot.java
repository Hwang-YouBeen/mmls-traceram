package com.mmls.lot.entity;

import com.mmls.product.entity.Product;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Entity
@Table(name = "production_lots")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ProductionLot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "lot_id")
    private Long id;

    @Column(name = "lot_number", nullable = false, unique = true, length = 50)
    private String lotNumber;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    @Column(nullable = false)
    private Integer quantity;

    @Column(name = "production_date", nullable = false)
    private LocalDate productionDate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private ProductionLotStatus status;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Builder
    private ProductionLot(String lotNumber, Product product, Integer quantity, LocalDate productionDate) {
        this.lotNumber = lotNumber;
        this.product = product;
        this.quantity = quantity;
        this.productionDate = productionDate;
        this.status = ProductionLotStatus.PLANNED;
    }

    @PrePersist
    void prePersist() {
        this.createdAt = LocalDateTime.now();
    }

    public void update(
            String lotNumber,
            Product product,
            Integer quantity,
            LocalDate productionDate,
            ProductionLotStatus status
    ) {
        if (lotNumber != null) {
            this.lotNumber = lotNumber;
        }
        if (product != null) {
            this.product = product;
        }
        if (quantity != null) {
            this.quantity = quantity;
        }
        if (productionDate != null) {
            this.productionDate = productionDate;
        }
        if (status != null) {
            this.status = status;
        }
    }
}
