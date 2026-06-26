package com.mmls.dashboard.projection;

public record TopDefectProjection(
        String defectName,
        Long count
) {
}
