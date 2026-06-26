package com.mmls.test.dto;

import com.mmls.test.entity.TestResultStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Schema(description = "Test result partial update request")
public record TestResultUpdateRequest(
        @Schema(description = "Module ID", example = "1")
        Long moduleId,

        @Schema(description = "Test type ID", example = "1")
        Long testTypeId,

        @Schema(description = "Defect type ID. Required for FAIL and omitted for PASS.", example = "1")
        Long defectTypeId,

        @Schema(description = "Measured value", example = "1.245")
        BigDecimal measuredValue,

        @Schema(description = "Standard value", example = "1.200")
        BigDecimal standardValue,

        @Schema(description = "Measurement unit", example = "V")
        @Pattern(regexp = ".*\\S.*", message = "must not be blank")
        @Size(max = 20)
        String unit,

        @Schema(description = "Test result", example = "PASS")
        TestResultStatus result,

        @Schema(description = "Tested timestamp", example = "2024-07-01T10:30:00")
        LocalDateTime testedAt
) {
}
