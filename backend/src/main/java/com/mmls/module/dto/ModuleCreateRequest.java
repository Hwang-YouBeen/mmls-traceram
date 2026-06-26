package com.mmls.module.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Schema(description = "Module create request")
public record ModuleCreateRequest(
        @Schema(description = "Module serial number", example = "SN-DDR5-LOT240701001-0001")
        @NotBlank
        @Size(max = 100)
        String serialNumber,

        @Schema(description = "Production LOT ID", example = "1")
        @NotNull
        Long productionLotId
) {
}
