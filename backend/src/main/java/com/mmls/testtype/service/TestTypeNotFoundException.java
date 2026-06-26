package com.mmls.testtype.service;

public class TestTypeNotFoundException extends RuntimeException {

    public TestTypeNotFoundException(Long id) {
        super("Test type not found: " + id);
    }
}
