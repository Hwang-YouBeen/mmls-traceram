package com.mmls.test.dto;

import com.mmls.test.entity.TestResult;
import com.mmls.test.entity.MeasurementUnit;
import com.mmls.test.entity.TestResultStatus;
import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Schema(description = "Test result response")
public record TestResultResponse(
        @Schema(description = "Test result ID", example = "1")
        Long id,

        @Schema(description = "Module ID", example = "1")
        Long moduleId,

        @Schema(description = "Module serial number", example = "SN-DDR5-LOT240701001-0001")
        String serialNumber,

        @Schema(description = "Test type ID", example = "1")
        Long testTypeId,

        @Schema(description = "Test type name", example = "Thermal")
        String testTypeName,

        @Schema(description = "Defect type ID", example = "1")
        Long defectTypeId,

        @Schema(description = "Defect type name", example = "Thermal Error")
        String defectTypeName,

        @Schema(description = "Measured value", example = "1.245")
        BigDecimal measuredValue,

        @Schema(description = "Standard value", example = "1.200")
        BigDecimal standardValue,

        @Schema(description = "Measurement unit", example = "VOLT")
        MeasurementUnit unit,

        @Schema(description = "Test result", example = "PASS")
        TestResultStatus result,

        @Schema(description = "Tested timestamp", example = "2024-07-01T10:30:00")
        LocalDateTime testedAt,

        @Schema(description = "Created timestamp")
        LocalDateTime createdAt
) {

    public static TestResultResponse from(TestResult testResult) {
        return new TestResultResponse(
                testResult.getId(),
                testResult.getModule().getId(),
                testResult.getModule().getSerialNumber(),
                testResult.getTestType().getId(),
                testResult.getTestType().getName(),
                testResult.getDefectType() == null ? null : testResult.getDefectType().getId(),
                testResult.getDefectType() == null ? null : testResult.getDefectType().getName(),
                testResult.getMeasuredValue(),
                testResult.getStandardValue(),
                testResult.getUnit(),
                testResult.getResult(),
                testResult.getTestedAt(),
                testResult.getCreatedAt()
        );
    }
}
