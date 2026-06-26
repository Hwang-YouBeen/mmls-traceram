package com.mmls.product.dto;

import com.mmls.product.entity.Product;
import com.mmls.product.entity.ProductStatus;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

@Schema(description = "Product response")
public record ProductResponse(
        @Schema(description = "Product ID", example = "1")
        Long id,

        @Schema(description = "Product code", example = "DDR5-32G-6400")
        String productCode,

        @Schema(description = "Product name", example = "DDR5 Gaming 32GB")
        String name,

        @Schema(description = "Memory type", example = "DDR5")
        String memoryType,

        @Schema(description = "Capacity in GB", example = "32")
        Integer capacityGb,

        @Schema(description = "Speed in MHz", example = "6400")
        Integer speedMhz,

        @Schema(description = "Product status", example = "ACTIVE")
        ProductStatus status,

        @Schema(description = "Created timestamp")
        LocalDateTime createdAt
) {

    public static ProductResponse from(Product product) {
        return new ProductResponse(
                product.getId(),
                product.getProductCode(),
                product.getName(),
                product.getMemoryType(),
                product.getCapacityGb(),
                product.getSpeedMhz(),
                product.getStatus(),
                product.getCreatedAt()
        );
    }
}
