package com.mmls.dashboard.controller;

import com.mmls.dashboard.dto.DashboardSummaryResponse;
import com.mmls.dashboard.dto.RecentFailTestResponse;
import com.mmls.dashboard.dto.TopDefectResponse;
import com.mmls.dashboard.service.DashboardService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Tag(name = "Dashboard", description = "Manufacturing dashboard query API")
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/dashboard")
public class DashboardController {

    private final DashboardService dashboardService;

    @Operation(summary = "Get dashboard summary")
    @GetMapping("/summary")
    public ResponseEntity<DashboardSummaryResponse> getSummary() {
        return ResponseEntity.ok(dashboardService.getSummary());
    }

    @Operation(summary = "Get top defects")
    @GetMapping("/top-defects")
    public ResponseEntity<List<TopDefectResponse>> getTopDefects() {
        return ResponseEntity.ok(dashboardService.getTopDefects());
    }

    @Operation(summary = "Get recent failed tests")
    @GetMapping("/recent-fails")
    public ResponseEntity<List<RecentFailTestResponse>> getRecentFailTests() {
        return ResponseEntity.ok(dashboardService.getRecentFailTests());
    }
}
