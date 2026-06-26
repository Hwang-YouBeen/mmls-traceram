package com.mmls.testtype.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Schema(description = "Test type partial update request")
public record TestTypeUpdateRequest(
        @Schema(description = "Test type name", example = "Thermal")
        @Pattern(regexp = ".*\\S.*", message = "must not be blank")
        @Size(max = 50)
        String name,

        @Schema(description = "Test type description", example = "Thermal stress validation")
        @Size(max = 255)
        String description
) {
}
