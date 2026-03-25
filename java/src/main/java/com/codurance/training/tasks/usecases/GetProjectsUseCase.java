package com.codurance.training.tasks.usecases;

import com.codurance.training.tasks.entities.Project;
import com.codurance.training.tasks.entities.Task;
import com.codurance.training.tasks.entities.TaskList;
import com.codurance.training.tasks.usecases.dto.ProjectDTO;
import com.codurance.training.tasks.usecases.dto.TaskDTO;

import java.util.ArrayList;
import java.util.List;

public class GetProjectsUseCase {
    private final TaskList taskList;

    public GetProjectsUseCase(TaskList taskList) {
        this.taskList = taskList;
    }

    public List<ProjectDTO> getProjects() {
        List<Project> projects = taskList.getProjects();
        List<ProjectDTO> result = new ArrayList<>();

        for (Project project : projects) {
            ProjectDTO p = new ProjectDTO();
            p.name = project.getName().value();
            p.tasks = new ArrayList<>();
            for (Task task : project.getTasks()) {
                TaskDTO t = new TaskDTO();
                t.id = task.getId().value();
                t.description = task.getDescription().value();
                t.done = task.isDone();
                p.tasks.add(t);
            }

            result.add(p);
        }
        return result;
    }
}