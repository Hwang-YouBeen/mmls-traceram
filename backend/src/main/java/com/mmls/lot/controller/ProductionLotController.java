package com.mmls.lot.controller;

import com.mmls.common.exception.ErrorResponse;
import com.mmls.lot.dto.ProductionLotCreateRequest;
import com.mmls.lot.dto.ProductionLotResponse;
import com.mmls.lot.dto.ProductionLotUpdateRequest;
import com.mmls.lot.service.ProductionLotService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.util.List;

@Tag(name = "Production LOT", description = "Production LOT transaction API")
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/lots")
public class ProductionLotController {

    private final ProductionLotService productionLotService;

    @Operation(summary = "Get production LOTs")
    @ApiResponse(responseCode = "200", description = "Production LOTs found")
    @GetMapping
    public ResponseEntity<List<ProductionLotResponse>> getProductionLots() {
        return ResponseEntity.ok(productionLotService.findAll());
    }

    @Operation(summary = "Get production LOT detail")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Production LOT found"),
            @ApiResponse(
                    responseCode = "404",
                    description = "Production LOT not found",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    @GetMapping("/{id}")
    public ResponseEntity<ProductionLotResponse> getProductionLot(@PathVariable Long id) {
        return ResponseEntity.ok(productionLotService.findById(id));
    }

    @Operation(summary = "Create production LOT")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Production LOT created"),
            @ApiResponse(
                    responseCode = "400",
                    description = "Validation failed",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Product not found",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    @PostMapping
    public ResponseEntity<ProductionLotResponse> createProductionLot(
            @Valid @RequestBody ProductionLotCreateRequest request
    ) {
        ProductionLotResponse response = productionLotService.create(request);
        return ResponseEntity.created(URI.create("/api/v1/lots/" + response.id())).body(response);
    }

    @Operation(summary = "Update production LOT")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Production LOT updated"),
            @ApiResponse(
                    responseCode = "400",
                    description = "Validation failed",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Production LOT or Product not found",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    @PatchMapping("/{id}")
    public ResponseEntity<ProductionLotResponse> updateProductionLot(
            @PathVariable Long id,
            @Valid @RequestBody ProductionLotUpdateRequest request
    ) {
        return ResponseEntity.ok(productionLotService.update(id, request));
    }

    @Operation(summary = "Delete production LOT")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Production LOT deleted", content = @Content),
            @ApiResponse(
                    responseCode = "404",
                    description = "Production LOT not found",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProductionLot(@PathVariable Long id) {
        productionLotService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
