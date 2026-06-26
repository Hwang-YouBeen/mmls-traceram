package com.mmls.defecttype.repository;

import com.mmls.defecttype.entity.DefectType;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DefectTypeRepository extends JpaRepository<DefectType, Long> {
}
