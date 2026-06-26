package com.mmls.lot.dto;

import com.mmls.lot.entity.ProductionLotStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

@Schema(description = "Production LOT partial update request")
public record ProductionLotUpdateRequest(
        @Schema(description = "LOT number", example = "LOT240701001")
        @Pattern(regexp = ".*\\S.*", message = "must not be blank")
        @Size(max = 50)
        String lotNumber,

        @Schema(description = "Product ID", example = "1")
        Long productId,

        @Schema(description = "Production quantity", example = "500")
        @Positive
        Integer quantity,

        @Schema(description = "Production date", example = "2024-07-01")
        LocalDate productionDate,

        @Schema(description = "LOT status", example = "IN_PROGRESS")
        ProductionLotStatus status
) {
}
