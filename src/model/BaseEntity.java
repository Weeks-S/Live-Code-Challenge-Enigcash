package model;

import service.impl.FileService;

public abstract class BaseEntity {
    private static long nextId = 1;

    public static long getId() {
        FileService.read();
        nextId = FileService.maxId;
        return nextId++;
    }
}
