package com.mmls.dashboard.service;

import com.mmls.dashboard.dto.DashboardSummaryResponse;
import com.mmls.dashboard.dto.RecentFailTestResponse;
import com.mmls.dashboard.dto.TopDefectResponse;
import com.mmls.dashboard.projection.RecentFailTestProjection;
import com.mmls.dashboard.projection.TopDefectProjection;
import com.mmls.dashboard.repository.DashboardRepository;
import com.mmls.test.entity.TestResultStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class DashboardService {

    private static final BigDecimal ONE_HUNDRED = new BigDecimal("100");

    private final DashboardRepository dashboardRepository;

    public DashboardSummaryResponse getSummary() {
        LocalDate today = LocalDate.now();
        Long todayProduction = dashboardRepository.findTodayProduction(today);
        Long todayTotalTests = dashboardRepository.countTestsBetween(today.atStartOfDay(), today.plusDays(1).atStartOfDay());
        Long todayPassTests = dashboardRepository.countTestsBetweenByResult(
                today.atStartOfDay(),
                today.plusDays(1).atStartOfDay(),
                TestResultStatus.PASS
        );
        Long totalTests = dashboardRepository.countTests();
        Long failedTests = dashboardRepository.countTestsByResult(TestResultStatus.FAIL);
        Long runningLotCount = dashboardRepository.countRunningLots();

        return new DashboardSummaryResponse(
                todayProduction,
                toPercentage(todayPassTests, todayTotalTests),
                toPercentage(failedTests, totalTests),
                runningLotCount
        );
    }

    public List<TopDefectResponse> getTopDefects() {
        return dashboardRepository.findTopDefects().stream()
                .map(DashboardService::toResponse)
                .toList();
    }

    public List<RecentFailTestResponse> getRecentFailTests() {
        return dashboardRepository.findRecentFailTests().stream()
                .map(DashboardService::toResponse)
                .toList();
    }

    private static BigDecimal toPercentage(Long numerator, Long denominator) {
        if (denominator == null || denominator == 0) {
            return BigDecimal.ZERO.setScale(2);
        }
        return BigDecimal.valueOf(numerator)
                .multiply(ONE_HUNDRED)
                .divide(BigDecimal.valueOf(denominator), 2, RoundingMode.HALF_UP);
    }

    private static TopDefectResponse toResponse(TopDefectProjection projection) {
        return new TopDefectResponse(projection.defectName(), projection.count());
    }

    private static RecentFailTestResponse toResponse(RecentFailTestProjection projection) {
        return new RecentFailTestResponse(
                projection.serialNumber(),
                projection.lotNumber(),
                projection.testType(),
                projection.defectType(),
                projection.testedAt()
        );
    }
}
