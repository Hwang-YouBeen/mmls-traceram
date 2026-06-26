package com.mmls.module.service;

public class ModuleNotFoundException extends RuntimeException {

    public ModuleNotFoundException(Long id) {
        super("Module not found: " + id);
    }
}
