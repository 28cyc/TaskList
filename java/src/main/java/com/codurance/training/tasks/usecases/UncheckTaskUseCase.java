package com.codurance.training.tasks.usecases;

import com.codurance.training.tasks.entities.Task;
import com.codurance.training.tasks.entities.TaskId;
import com.codurance.training.tasks.entities.TaskList;

public class UncheckTaskUseCase {
    private final TaskList taskList;

    public UncheckTaskUseCase(TaskList taskList) {
        this.taskList = taskList;
    }

    public boolean uncheckTask(long id) {
        Task task = taskList.findTaskById(new TaskId(id));
        if (task == null) {
            return false;
        }
        task.markAsUndone();
        return true;
    }
}
