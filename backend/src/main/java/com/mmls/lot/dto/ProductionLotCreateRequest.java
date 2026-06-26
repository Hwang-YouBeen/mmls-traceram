package com.mmls.lot.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

@Schema(description = "Production LOT create request")
public record ProductionLotCreateRequest(
        @Schema(description = "LOT number", example = "LOT240701001")
        @NotBlank
        @Size(max = 50)
        String lotNumber,

        @Schema(description = "Product ID", example = "1")
        @NotNull
        Long productId,

        @Schema(description = "Production quantity", example = "500")
        @Positive
        Integer quantity,

        @Schema(description = "Production date", example = "2024-07-01")
        @NotNull
        LocalDate productionDate
) {
}
