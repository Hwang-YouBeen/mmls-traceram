package com.mmls.defecttype.dto;

import com.mmls.defecttype.entity.DefectSeverity;
import com.mmls.defecttype.entity.DefectType;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

@Schema(description = "Defect type response")
public record DefectTypeResponse(
        @Schema(description = "Defect type ID", example = "1")
        Long id,

        @Schema(description = "Defect type name", example = "Thermal Error")
        String name,

        @Schema(description = "Defect severity", example = "HIGH")
        DefectSeverity severity,

        @Schema(description = "Defect type description", example = "Thermal threshold failure")
        String description,

        @Schema(description = "Created timestamp")
        LocalDateTime createdAt,

        @Schema(description = "Updated timestamp")
        LocalDateTime updatedAt
) {

    public static DefectTypeResponse from(DefectType defectType) {
        return new DefectTypeResponse(
                defectType.getId(),
                defectType.getName(),
                defectType.getSeverity(),
                defectType.getDescription(),
                defectType.getCreatedAt(),
                defectType.getUpdatedAt()
        );
    }
}
