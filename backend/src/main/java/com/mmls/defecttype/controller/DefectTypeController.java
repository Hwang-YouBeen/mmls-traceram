package com.mmls.defecttype.controller;

import com.mmls.common.exception.ErrorResponse;
import com.mmls.defecttype.dto.DefectTypeCreateRequest;
import com.mmls.defecttype.dto.DefectTypeResponse;
import com.mmls.defecttype.dto.DefectTypeUpdateRequest;
import com.mmls.defecttype.service.DefectTypeService;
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

@Tag(name = "Defect Type", description = "Defect type master data API")
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/defect-types")
public class DefectTypeController {

    private final DefectTypeService defectTypeService;

    @Operation(summary = "Get defect types")
    @ApiResponse(responseCode = "200", description = "Defect types found")
    @GetMapping
    public ResponseEntity<List<DefectTypeResponse>> getDefectTypes() {
        return ResponseEntity.ok(defectTypeService.findAll());
    }

    @Operation(summary = "Get defect type detail")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Defect type found"),
            @ApiResponse(responseCode = "404", description = "Defect type not found",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    @GetMapping("/{id}")
    public ResponseEntity<DefectTypeResponse> getDefectType(@PathVariable Long id) {
        return ResponseEntity.ok(defectTypeService.findById(id));
    }

    @Operation(summary = "Create defect type")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Defect type created"),
            @ApiResponse(responseCode = "400", description = "Validation failed",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    @PostMapping
    public ResponseEntity<DefectTypeResponse> createDefectType(@Valid @RequestBody DefectTypeCreateRequest request) {
        DefectTypeResponse response = defectTypeService.create(request);
        return ResponseEntity.created(URI.create("/api/v1/defect-types/" + response.id())).body(response);
    }

    @Operation(summary = "Update defect type")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Defect type updated"),
            @ApiResponse(responseCode = "400", description = "Validation failed",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Defect type not found",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    @PatchMapping("/{id}")
    public ResponseEntity<DefectTypeResponse> updateDefectType(
            @PathVariable Long id,
            @Valid @RequestBody DefectTypeUpdateRequest request
    ) {
        return ResponseEntity.ok(defectTypeService.update(id, request));
    }

    @Operation(summary = "Delete defect type")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Defect type deleted", content = @Content),
            @ApiResponse(responseCode = "404", description = "Defect type not found",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDefectType(@PathVariable Long id) {
        defectTypeService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
