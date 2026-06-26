package com.mmls.defecttype.entity;

import com.mmls.common.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Entity
@Table(name = "defect_types")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class DefectType extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "defect_type_id")
    private Long id;

    @Column(nullable = false, unique = true, length = 50)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private DefectSeverity severity;

    @Column(length = 255)
    private String description;

    @Builder
    private DefectType(String name, DefectSeverity severity, String description) {
        this.name = name;
        this.severity = severity;
        this.description = description;
    }

    public void update(String name, DefectSeverity severity, String description) {
        if (name != null) {
            this.name = name;
        }
        if (severity != null) {
            this.severity = severity;
        }
        if (description != null) {
            this.description = description;
        }
    }
}
