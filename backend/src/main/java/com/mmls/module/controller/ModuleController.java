package com.mmls.module.controller;

import com.mmls.common.exception.ErrorResponse;
import com.mmls.module.dto.ModuleCreateRequest;
import com.mmls.module.dto.ModuleResponse;
import com.mmls.module.dto.ModuleUpdateRequest;
import com.mmls.module.service.ModuleService;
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

@Tag(name = "Module", description = "Memory module traceability API")
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/modules")
public class ModuleController {

    private final ModuleService moduleService;

    @Operation(summary = "Get modules")
    @ApiResponse(responseCode = "200", description = "Modules found")
    @GetMapping
    public ResponseEntity<List<ModuleResponse>> getModules() {
        return ResponseEntity.ok(moduleService.findAll());
    }

    @Operation(summary = "Get module detail")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Module found"),
            @ApiResponse(
                    responseCode = "404",
                    description = "Module not found",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    @GetMapping("/{id}")
    public ResponseEntity<ModuleResponse> getModule(@PathVariable Long id) {
        return ResponseEntity.ok(moduleService.findById(id));
    }

    @Operation(summary = "Create module")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Module created"),
            @ApiResponse(
                    responseCode = "400",
                    description = "Validation failed",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Production LOT not found",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    @PostMapping
    public ResponseEntity<ModuleResponse> createModule(@Valid @RequestBody ModuleCreateRequest request) {
        ModuleResponse response = moduleService.create(request);
        return ResponseEntity.created(URI.create("/api/v1/modules/" + response.id())).body(response);
    }

    @Operation(summary = "Update module")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Module updated"),
            @ApiResponse(
                    responseCode = "400",
                    description = "Validation failed",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Module or Production LOT not found",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    @PatchMapping("/{id}")
    public ResponseEntity<ModuleResponse> updateModule(
            @PathVariable Long id,
            @Valid @RequestBody ModuleUpdateRequest request
    ) {
        return ResponseEntity.ok(moduleService.update(id, request));
    }

    @Operation(summary = "Delete module")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Module deleted", content = @Content),
            @ApiResponse(
                    responseCode = "404",
                    description = "Module not found",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteModule(@PathVariable Long id) {
        moduleService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
