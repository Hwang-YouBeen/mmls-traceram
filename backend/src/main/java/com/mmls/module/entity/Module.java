package com.mmls.module.entity;

import com.mmls.common.entity.BaseEntity;
import com.mmls.lot.entity.ProductionLot;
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
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Entity
@Table(name = "modules")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Module extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "module_id")
    private Long id;

    @Column(name = "serial_number", nullable = false, unique = true, length = 100)
    private String serialNumber;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "lot_id", nullable = false)
    private ProductionLot productionLot;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private ModuleStatus status;

    @Builder
    private Module(String serialNumber, ProductionLot productionLot) {
        this.serialNumber = serialNumber;
        this.productionLot = productionLot;
        this.status = ModuleStatus.CREATED;
    }

    public void update(String serialNumber, ProductionLot productionLot, ModuleStatus status) {
        if (serialNumber != null) {
            this.serialNumber = serialNumber;
        }
        if (productionLot != null) {
            this.productionLot = productionLot;
        }
        if (status != null) {
            this.status = status;
        }
    }

    public void markPass() {
        this.status = ModuleStatus.PASS;
    }

    public void markFail() {
        this.status = ModuleStatus.FAIL;
    }
}
