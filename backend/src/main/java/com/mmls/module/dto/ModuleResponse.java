package com.mmls.module.dto;

import com.mmls.module.entity.Module;
import com.mmls.module.entity.ModuleStatus;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

@Schema(description = "Module response")
public record ModuleResponse(
        @Schema(description = "Module ID", example = "1")
        Long id,

        @Schema(description = "Module serial number", example = "SN-DDR5-LOT240701001-0001")
        String serialNumber,

        @Schema(description = "Production LOT ID", example = "1")
        Long productionLotId,

        @Schema(description = "LOT number", example = "LOT240701001")
        String lotNumber,

        @Schema(description = "Module status", example = "CREATED")
        ModuleStatus status,

        @Schema(description = "Created timestamp")
        LocalDateTime createdAt
) {

    public static ModuleResponse from(Module module) {
        return new ModuleResponse(
                module.getId(),
                module.getSerialNumber(),
                module.getProductionLot().getId(),
                module.getProductionLot().getLotNumber(),
                module.getStatus(),
                module.getCreatedAt()
        );
    }
}
