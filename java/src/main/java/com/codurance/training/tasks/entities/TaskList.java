package com.codurance.training.tasks.entities;

import java.util.*;

public final class TaskList {
    private final List<Project> projects = new ArrayList<>();
    private long lastTaskIdValue = 0;

    public List<Project> getProjects() {
        return projects;
    }

    public void addProject(ProjectName name) {
        projects.add(new Project(name));
    }

    public Project findProjectByName(ProjectName name) {
        for (Project project : projects) {
            if (project.getName().value().equals(name.value())) {
                return project;
            }
        }
        return null;
    }

    public Task findTaskById(TaskId id) {
        for (Project project : projects) {
            Task task = project.findTaskById(id);
            if (task != null) {
                return task;
            }
        }
        return null;
    }

    public boolean addTask(ProjectName projectName, TaskDescription description) {
        Project project = findProjectByName(projectName);
        if (project == null) {
            return false;
        }

        project.addTask(new Task(nextTaskId(), description));
        return true;
    }

    private TaskId nextTaskId() {
        return new TaskId(++lastTaskIdValue);
    }
}
