package com.codurance.training.tasks.usecases;

import com.codurance.training.tasks.entities.ProjectName;
import com.codurance.training.tasks.entities.TaskList;

public class AddProjectUseCase {
    private final TaskList taskList;

    public AddProjectUseCase(TaskList taskList) {
        this.taskList = taskList;
    }

    public void addProject(String name) {
        taskList.addProject(new ProjectName(name));
    }
}
