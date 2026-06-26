package com.mmls.test.controller;

import com.mmls.common.exception.ErrorResponse;
import com.mmls.test.dto.TestResultCreateRequest;
import com.mmls.test.dto.TestResultResponse;
import com.mmls.test.dto.TestResultUpdateRequest;
import com.mmls.test.service.TestResultService;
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

@Tag(name = "Test Result", description = "Module test result API")
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1")
public class TestResultController {

    private final TestResultService testResultService;

    @Operation(summary = "Get test results")
    @ApiResponse(responseCode = "200", description = "Test results found")
    @GetMapping("/tests")
    public ResponseEntity<List<TestResultResponse>> getTestResults() {
        return ResponseEntity.ok(testResultService.findAll());
    }

    @Operation(summary = "Get test result detail")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Test result found"),
            @ApiResponse(
                    responseCode = "404",
                    description = "Test result not found",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    @GetMapping("/tests/{id}")
    public ResponseEntity<TestResultResponse> getTestResult(@PathVariable Long id) {
        return ResponseEntity.ok(testResultService.findById(id));
    }

    @Operation(summary = "Get test results by module")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Module test results found"),
            @ApiResponse(
                    responseCode = "404",
                    description = "Module not found",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    @GetMapping("/modules/{id}/tests")
    public ResponseEntity<List<TestResultResponse>> getTestResultsByModule(@PathVariable Long id) {
        return ResponseEntity.ok(testResultService.findByModuleId(id));
    }

    @Operation(summary = "Create test result")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Test result created"),
            @ApiResponse(
                    responseCode = "400",
                    description = "Validation failed",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Module, TestType, or DefectType not found",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    @PostMapping("/tests")
    public ResponseEntity<TestResultResponse> createTestResult(
            @Valid @RequestBody TestResultCreateRequest request
    ) {
        TestResultResponse response = testResultService.create(request);
        return ResponseEntity.created(URI.create("/api/v1/tests/" + response.id())).body(response);
    }

    @Operation(summary = "Update test result")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Test result updated"),
            @ApiResponse(
                    responseCode = "400",
                    description = "Validation failed",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Test result, Module, TestType, or DefectType not found",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    @PatchMapping("/tests/{id}")
    public ResponseEntity<TestResultResponse> updateTestResult(
            @PathVariable Long id,
            @Valid @RequestBody TestResultUpdateRequest request
    ) {
        return ResponseEntity.ok(testResultService.update(id, request));
    }

    @Operation(summary = "Delete test result")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Test result deleted", content = @Content),
            @ApiResponse(
                    responseCode = "404",
                    description = "Test result not found",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    @DeleteMapping("/tests/{id}")
    public ResponseEntity<Void> deleteTestResult(@PathVariable Long id) {
        testResultService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
