package com.mmls.test.repository;

import com.mmls.test.entity.TestResult;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TestResultRepository extends JpaRepository<TestResult, Long> {

    List<TestResult> findByModuleId(Long moduleId);
}
