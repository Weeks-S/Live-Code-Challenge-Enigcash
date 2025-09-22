package model;

import service.impl.FileService;

import java.time.LocalTime;

public abstract class BaseEntity {
    private static long nextId = 1;
    private static LocalTime createdAt = LocalTime.now();

    public static LocalTime getTime() {
        return createdAt;
    }

    public static long getId() {
        FileService.read();
        nextId = FileService.maxId + 1;
        return nextId++;
    }
}
