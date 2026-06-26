package com.mmls.testtype.controller;

import com.mmls.common.exception.ErrorResponse;
import com.mmls.testtype.dto.TestTypeCreateRequest;
import com.mmls.testtype.dto.TestTypeResponse;
import com.mmls.testtype.dto.TestTypeUpdateRequest;
import com.mmls.testtype.service.TestTypeService;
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

@Tag(name = "Test Type", description = "Test type master data API")
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/test-types")
public class TestTypeController {

    private final TestTypeService testTypeService;

    @Operation(summary = "Get test types")
    @ApiResponse(responseCode = "200", description = "Test types found")
    @GetMapping
    public ResponseEntity<List<TestTypeResponse>> getTestTypes() {
        return ResponseEntity.ok(testTypeService.findAll());
    }

    @Operation(summary = "Get test type detail")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Test type found"),
            @ApiResponse(responseCode = "404", description = "Test type not found",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    @GetMapping("/{id}")
    public ResponseEntity<TestTypeResponse> getTestType(@PathVariable Long id) {
        return ResponseEntity.ok(testTypeService.findById(id));
    }

    @Operation(summary = "Create test type")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Test type created"),
            @ApiResponse(responseCode = "400", description = "Validation failed",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    @PostMapping
    public ResponseEntity<TestTypeResponse> createTestType(@Valid @RequestBody TestTypeCreateRequest request) {
        TestTypeResponse response = testTypeService.create(request);
        return ResponseEntity.created(URI.create("/api/v1/test-types/" + response.id())).body(response);
    }

    @Operation(summary = "Update test type")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Test type updated"),
            @ApiResponse(responseCode = "400", description = "Validation failed",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Test type not found",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    @PatchMapping("/{id}")
    public ResponseEntity<TestTypeResponse> updateTestType(
            @PathVariable Long id,
            @Valid @RequestBody TestTypeUpdateRequest request
    ) {
        return ResponseEntity.ok(testTypeService.update(id, request));
    }

    @Operation(summary = "Delete test type")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Test type deleted", content = @Content),
            @ApiResponse(responseCode = "404", description = "Test type not found",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTestType(@PathVariable Long id) {
        testTypeService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
