package com.mmls.dashboard.projection;

import java.time.LocalDateTime;

public record RecentFailTestProjection(
        String serialNumber,
        String lotNumber,
        String testType,
        String defectType,
        LocalDateTime testedAt
) {
}
