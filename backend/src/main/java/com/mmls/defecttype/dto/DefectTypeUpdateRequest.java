package com.mmls.defecttype.dto;

import com.mmls.defecttype.entity.DefectSeverity;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Schema(description = "Defect type partial update request")
public record DefectTypeUpdateRequest(
        @Schema(description = "Defect type name", example = "Thermal Error")
        @Pattern(regexp = ".*\\S.*", message = "must not be blank")
        @Size(max = 50)
        String name,

        @Schema(description = "Defect severity", example = "HIGH")
        DefectSeverity severity,

        @Schema(description = "Defect type description", example = "Thermal threshold failure")
        @Size(max = 255)
        String description
) {
}
