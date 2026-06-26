package com.mmls.dashboard.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Top defect response")
public record TopDefectResponse(
        @Schema(description = "Defect type name", example = "Thermal Error")
        String defectName,

        @Schema(description = "Defect count", example = "12")
        Long count
) {
}
