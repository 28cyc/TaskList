package com.codurance.training.tasks.usecases;

import com.codurance.training.tasks.entities.TaskDescription;
import com.codurance.training.tasks.entities.ProjectName;
import com.codurance.training.tasks.entities.TaskList;

public class AddTaskUseCase {
    private final TaskList taskList;

    public AddTaskUseCase(TaskList taskList) {
        this.taskList = taskList;
    }

    public boolean addTask(String projectName, String description) {
        return taskList.addTask(new ProjectName(projectName), new TaskDescription(description));
    }
}
