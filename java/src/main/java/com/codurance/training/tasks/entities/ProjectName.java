package com.codurance.training.tasks.entities;

public final class ProjectName {
    private final String value;

    public ProjectName(String value) {
        if (value == null || value.isEmpty()) {
            throw new IllegalArgumentException("Project name cannot be empty");
        }
        this.value = value;
    }

    public String value() {
        return value;
    }
}