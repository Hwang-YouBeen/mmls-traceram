package com.mmls.testtype.repository;

import com.mmls.testtype.entity.TestType;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TestTypeRepository extends JpaRepository<TestType, Long> {
}
