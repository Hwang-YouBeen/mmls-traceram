package com.mmls.defecttype.service;

public class DefectTypeNotFoundException extends RuntimeException {

    public DefectTypeNotFoundException(Long id) {
        super("Defect type not found: " + id);
    }
}
