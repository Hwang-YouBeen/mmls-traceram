package com.mmls.test.entity;

import com.mmls.common.entity.BaseEntity;
import com.mmls.defecttype.entity.DefectType;
import com.mmls.module.entity.Module;
import com.mmls.testtype.entity.TestType;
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

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Entity
@Table(name = "test_results")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class TestResult extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "test_id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "module_id", nullable = false)
    private Module module;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "test_type_id", nullable = false)
    private TestType testType;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "defect_type_id")
    private DefectType defectType;

    @Column(name = "measured_value", nullable = false, precision = 12, scale = 3)
    private BigDecimal measuredValue;

    @Column(name = "standard_value", nullable = false, precision = 12, scale = 3)
    private BigDecimal standardValue;

    @Column(nullable = false, length = 20)
    private String unit;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private TestResultStatus result;

    @Column(name = "tested_at", nullable = false)
    private LocalDateTime testedAt;

    @Builder
    private TestResult(
            Module module,
            TestType testType,
            DefectType defectType,
            BigDecimal measuredValue,
            BigDecimal standardValue,
            String unit,
            TestResultStatus result,
            LocalDateTime testedAt
    ) {
        this.module = module;
        this.testType = testType;
        this.defectType = defectType;
        this.measuredValue = measuredValue;
        this.standardValue = standardValue;
        this.unit = unit;
        this.result = result;
        this.testedAt = testedAt;
    }

    public void update(
            Module module,
            TestType testType,
            DefectType defectType,
            BigDecimal measuredValue,
            BigDecimal standardValue,
            String unit,
            TestResultStatus result,
            LocalDateTime testedAt
    ) {
        if (module != null) {
            this.module = module;
        }
        if (testType != null) {
            this.testType = testType;
        }
        this.defectType = defectType;
        if (measuredValue != null) {
            this.measuredValue = measuredValue;
        }
        if (standardValue != null) {
            this.standardValue = standardValue;
        }
        if (unit != null) {
            this.unit = unit;
        }
        if (result != null) {
            this.result = result;
        }
        if (testedAt != null) {
            this.testedAt = testedAt;
        }
    }
}
