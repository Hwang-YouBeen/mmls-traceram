package com.mmls.module.dto;

import com.mmls.module.entity.ModuleStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Schema(description = "Module partial update request")
public record ModuleUpdateRequest(
        @Schema(description = "Module serial number", example = "SN-DDR5-LOT240701001-0001")
        @Pattern(regexp = ".*\\S.*", message = "must not be blank")
        @Size(max = 100)
        String serialNumber,

        @Schema(description = "Production LOT ID", example = "1")
        Long productionLotId,

        @Schema(description = "Module status", example = "PASS")
        ModuleStatus status
) {
}
