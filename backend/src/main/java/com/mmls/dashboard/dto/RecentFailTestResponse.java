package com.mmls.dashboard.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

@Schema(description = "Recent failed test response")
public record RecentFailTestResponse(
        @Schema(description = "Module serial number", example = "SN-DDR5-LOT240701001-0001")
        String serialNumber,

        @Schema(description = "LOT number", example = "LOT240701001")
        String lotNumber,

        @Schema(description = "Test type name", example = "Thermal")
        String testType,

        @Schema(description = "Defect type name", example = "Thermal Error")
        String defectType,

        @Schema(description = "Tested timestamp", example = "2024-07-01T10:30:00")
        LocalDateTime testedAt
) {
}
