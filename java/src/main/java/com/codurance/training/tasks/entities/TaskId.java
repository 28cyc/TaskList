package com.codurance.training.tasks.entities;

public final class TaskId {
    private final long value;

    public TaskId(long value) {
        if (value <= 0) throw new IllegalArgumentException();
        this.value = value;
    }

    public long value() {
        return value;
    }
}
