package com.mmls.dashboard.repository;

import com.mmls.dashboard.projection.RecentFailTestProjection;
import com.mmls.dashboard.projection.TopDefectProjection;
import com.mmls.lot.entity.ProductionLotStatus;
import com.mmls.test.entity.TestResultStatus;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Repository
@RequiredArgsConstructor
public class DashboardRepository {

    private static final int TOP_DEFECT_LIMIT = 5;
    private static final int RECENT_FAIL_LIMIT = 10;

    private final EntityManager entityManager;

    public Long findTodayProduction(LocalDate today) {
        return entityManager.createQuery("""
                        select coalesce(sum(lot.quantity), 0)
                        from ProductionLot lot
                        where lot.productionDate = :today
                        """, Long.class)
                .setParameter("today", today)
                .getSingleResult();
    }

    public Long countTestsBetween(LocalDateTime startInclusive, LocalDateTime endExclusive) {
        return entityManager.createQuery("""
                        select count(testResult.id)
                        from TestResult testResult
                        where testResult.testedAt >= :startInclusive
                          and testResult.testedAt < :endExclusive
                        """, Long.class)
                .setParameter("startInclusive", startInclusive)
                .setParameter("endExclusive", endExclusive)
                .getSingleResult();
    }

    public Long countTestsBetweenByResult(
            LocalDateTime startInclusive,
            LocalDateTime endExclusive,
            TestResultStatus result
    ) {
        return entityManager.createQuery("""
                        select count(testResult.id)
                        from TestResult testResult
                        where testResult.testedAt >= :startInclusive
                          and testResult.testedAt < :endExclusive
                          and testResult.result = :result
                        """, Long.class)
                .setParameter("startInclusive", startInclusive)
                .setParameter("endExclusive", endExclusive)
                .setParameter("result", result)
                .getSingleResult();
    }

    public Long countTests() {
        return entityManager.createQuery("""
                        select count(testResult.id)
                        from TestResult testResult
                        """, Long.class)
                .getSingleResult();
    }

    public Long countTestsByResult(TestResultStatus result) {
        return entityManager.createQuery("""
                        select count(testResult.id)
                        from TestResult testResult
                        where testResult.result = :result
                        """, Long.class)
                .setParameter("result", result)
                .getSingleResult();
    }

    public Long countRunningLots() {
        return entityManager.createQuery("""
                        select count(lot.id)
                        from ProductionLot lot
                        where lot.status = :status
                        """, Long.class)
                .setParameter("status", ProductionLotStatus.IN_PROGRESS)
                .getSingleResult();
    }

    public List<TopDefectProjection> findTopDefects() {
        return entityManager.createQuery("""
                        select new com.mmls.dashboard.projection.TopDefectProjection(
                            defectType.name,
                            count(testResult.id)
                        )
                        from TestResult testResult
                        join testResult.defectType defectType
                        where testResult.result = :result
                        group by defectType.name
                        order by count(testResult.id) desc, defectType.name asc
                        """, TopDefectProjection.class)
                .setParameter("result", TestResultStatus.FAIL)
                .setMaxResults(TOP_DEFECT_LIMIT)
                .getResultList();
    }

    public List<RecentFailTestProjection> findRecentFailTests() {
        return entityManager.createQuery("""
                        select new com.mmls.dashboard.projection.RecentFailTestProjection(
                            module.serialNumber,
                            lot.lotNumber,
                            testType.name,
                            defectType.name,
                            testResult.testedAt
                        )
                        from TestResult testResult
                        join testResult.module module
                        join module.productionLot lot
                        join testResult.testType testType
                        join testResult.defectType defectType
                        where testResult.result = :result
                        order by testResult.testedAt desc, testResult.id desc
                        """, RecentFailTestProjection.class)
                .setParameter("result", TestResultStatus.FAIL)
                .setMaxResults(RECENT_FAIL_LIMIT)
                .getResultList();
    }
}
