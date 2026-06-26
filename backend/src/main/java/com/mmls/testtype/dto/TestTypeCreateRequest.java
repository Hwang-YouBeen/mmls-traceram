package com.mmls.testtype.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Schema(description = "Test type create request")
public record TestTypeCreateRequest(
        @Schema(description = "Test type name", example = "Thermal")
        @NotBlank
        @Size(max = 50)
        String name,

        @Schema(description = "Test type description", example = "Thermal stress validation")
        @Size(max = 255)
        String description
) {
}
