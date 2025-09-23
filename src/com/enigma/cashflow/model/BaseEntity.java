package com.enigma.cashflow.model;

import com.enigma.cashflow.service.impl.FileService;

public abstract class BaseEntity {
    private static long nextId = FileService.maxId;

    public static long getId() {
        return nextId++;
    }
}
