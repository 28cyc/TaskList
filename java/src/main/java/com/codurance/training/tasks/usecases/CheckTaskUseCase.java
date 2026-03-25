package com.codurance.training.tasks.usecases;

import com.codurance.training.tasks.entities.Task;
import com.codurance.training.tasks.entities.TaskId;
import com.codurance.training.tasks.entities.TaskList;

public class CheckTaskUseCase {
    private final TaskList taskList;

    public CheckTaskUseCase(TaskList taskList) {
        this.taskList = taskList;
    }

    public boolean checkTask(long id) {
        Task task = taskList.findTaskById(new TaskId(id));
        if (task == null) {
            return false;
        }
        task.markAsDone();
        return true;
    }
}
