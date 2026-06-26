package com.mmls.test.service;

public class TestResultNotFoundException extends RuntimeException {

    public TestResultNotFoundException(Long id) {
        super("Test result not found: " + id);
    }
}
