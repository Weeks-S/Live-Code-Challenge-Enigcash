package model;

import java.time.LocalDateTime;
import java.time.LocalTime;

public abstract class BaseEntity {
    private static long id = 1;
    private static final LocalTime createdAt = LocalTime.now();

    public static LocalTime getTime() {
        return createdAt;
    }

    public static long getId() {
        return id++;
    }
}
