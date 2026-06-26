package com.mmls.testtype.dto;

import com.mmls.testtype.entity.TestType;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

@Schema(description = "Test type response")
public record TestTypeResponse(
        @Schema(description = "Test type ID", example = "1")
        Long id,

        @Schema(description = "Test type name", example = "Thermal")
        String name,

        @Schema(description = "Test type description", example = "Thermal stress validation")
        String description,

        @Schema(description = "Created timestamp")
        LocalDateTime createdAt,

        @Schema(description = "Updated timestamp")
        LocalDateTime updatedAt
) {

    public static TestTypeResponse from(TestType testType) {
        return new TestTypeResponse(
                testType.getId(),
                testType.getName(),
                testType.getDescription(),
                testType.getCreatedAt(),
                testType.getUpdatedAt()
        );
    }
}
