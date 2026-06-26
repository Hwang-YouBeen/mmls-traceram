package com.mmls.defecttype.dto;

import com.mmls.defecttype.entity.DefectSeverity;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Schema(description = "Defect type create request")
public record DefectTypeCreateRequest(
        @Schema(description = "Defect type name", example = "Thermal Error")
        @NotBlank
        @Size(max = 50)
        String name,

        @Schema(description = "Defect severity", example = "HIGH")
        @NotNull
        DefectSeverity severity,

        @Schema(description = "Defect type description", example = "Thermal threshold failure")
        @Size(max = 255)
        String description
) {
}
