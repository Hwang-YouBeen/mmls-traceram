package com.mmls.lot.dto;

import com.mmls.lot.entity.ProductionLot;
import com.mmls.lot.entity.ProductionLotStatus;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Schema(description = "Production LOT response")
public record ProductionLotResponse(
        @Schema(description = "LOT ID", example = "1")
        Long id,

        @Schema(description = "LOT number", example = "LOT240701001")
        String lotNumber,

        @Schema(description = "Product ID", example = "1")
        Long productId,

        @Schema(description = "Product name", example = "DDR5 Gaming 32GB")
        String productName,

        @Schema(description = "Production quantity", example = "500")
        Integer quantity,

        @Schema(description = "LOT status", example = "PLANNED")
        ProductionLotStatus status,

        @Schema(description = "Production date", example = "2024-07-01")
        LocalDate productionDate,

        @Schema(description = "Created timestamp")
        LocalDateTime createdAt
) {

    public static ProductionLotResponse from(ProductionLot lot) {
        return new ProductionLotResponse(
                lot.getId(),
                lot.getLotNumber(),
                lot.getProduct().getId(),
                lot.getProduct().getName(),
                lot.getQuantity(),
                lot.getStatus(),
                lot.getProductionDate(),
                lot.getCreatedAt()
        );
    }
}
