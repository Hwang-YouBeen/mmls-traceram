package com.mmls.test.dto;

import com.mmls.test.entity.TestResultStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Schema(description = "Test result create request")
public record TestResultCreateRequest(
        @Schema(description = "Module ID", example = "1")
        @NotNull
        Long moduleId,

        @Schema(description = "Test type ID", example = "1")
        @NotNull
        Long testTypeId,

        @Schema(description = "Defect type ID. Required for FAIL and omitted for PASS.", example = "1")
        Long defectTypeId,

        @Schema(description = "Measured value", example = "1.245")
        @NotNull
        BigDecimal measuredValue,

        @Schema(description = "Standard value", example = "1.200")
        @NotNull
        BigDecimal standardValue,

        @Schema(description = "Measurement unit", example = "V")
        @NotBlank
        @Size(max = 20)
        String unit,

        @Schema(description = "Test result", example = "PASS")
        @NotNull
        TestResultStatus result,

        @Schema(description = "Tested timestamp", example = "2024-07-01T10:30:00")
        @NotNull
        LocalDateTime testedAt
) {
}
