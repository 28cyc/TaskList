package com.codurance.training.tasks.entities;

import java.util.ArrayList;
import java.util.List;

public final class Project {
    private final ProjectName name;
    private final List<Task> tasks = new ArrayList<>();

    public Project(ProjectName name) {
        this.name = name;
    }

    public ProjectName getName() {
        return name;
    }

    public List<Task> getTasks() {
        return tasks;
    }

    public void addTask(Task task) {
        tasks.add(task);
    }

    public Task findTaskById(TaskId id) {
        for (Task task : tasks) {
            if (task.getId().value() == id.value()) {
                return task;
            }
        }
        return null;
    }
}
