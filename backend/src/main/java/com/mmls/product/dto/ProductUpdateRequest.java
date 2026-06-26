package com.mmls.product.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

@Schema(description = "Product partial update request")
public record ProductUpdateRequest(
        @Schema(description = "Product code", example = "DDR5-32G-6400")
        @Pattern(regexp = ".*\\S.*", message = "must not be blank")
        @Size(max = 50)
        String productCode,

        @Schema(description = "Product name", example = "DDR5 Gaming 32GB")
        @Pattern(regexp = ".*\\S.*", message = "must not be blank")
        @Size(max = 100)
        String name,

        @Schema(description = "Memory type", example = "DDR5")
        @Size(max = 50)
        String memoryType,

        @Schema(description = "Capacity in GB", example = "32")
        @Positive
        Integer capacityGb,

        @Schema(description = "Speed in MHz", example = "6400")
        @Positive
        Integer speedMhz
) {
}
