package com.codurance.training.tasks.entities;

public final class TaskDescription {
    private final String value;

    public TaskDescription(String value) {
        if (value == null || value.isEmpty()) {
            throw new IllegalArgumentException("Description cannot be empty");
        }
        this.value = value;
    }

    public String value() {
        return value;
    }
}