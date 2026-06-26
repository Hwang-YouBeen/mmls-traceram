package com.mmls.dashboard.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;

@Schema(description = "Manufacturing dashboard summary response")
public record DashboardSummaryResponse(
        @Schema(description = "Today's planned production quantity", example = "500")
        Long todayProduction,

        @Schema(description = "Today's test yield percentage", example = "98.50")
        BigDecimal todayYield,

        @Schema(description = "Current defect rate percentage", example = "1.50")
        BigDecimal currentDefectRate,

        @Schema(description = "Number of running LOTs", example = "3")
        Long runningLotCount
) {
}
