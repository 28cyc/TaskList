package com.codurance.training.tasks.adapters;

import com.codurance.training.tasks.usecases.*;
import com.codurance.training.tasks.usecases.dto.ProjectDTO;
import com.codurance.training.tasks.usecases.dto.TaskDTO;

public class TaskListAdapter {
    private final CheckTaskUseCase checkTaskUseCase;
    private final UncheckTaskUseCase uncheckTaskUseCase;
    private final AddTaskUseCase addTaskUseCase;
    private final AddProjectUseCase addProjectUseCase;
    private final GetProjectsUseCase getProjectsUseCase;

    public TaskListAdapter(
            CheckTaskUseCase checkTaskUseCase,
            UncheckTaskUseCase uncheckTaskUseCase,
            AddTaskUseCase addTaskUseCase,
            AddProjectUseCase addProjectUseCase,
            GetProjectsUseCase getProjectsUseCase
    ) {
        this.checkTaskUseCase = checkTaskUseCase;
        this.uncheckTaskUseCase = uncheckTaskUseCase;
        this.addTaskUseCase = addTaskUseCase;
        this.addProjectUseCase = addProjectUseCase;
        this.getProjectsUseCase = getProjectsUseCase;
    }

    public String execute(String commandLine) {
        String[] commandRest = commandLine.split(" ", 2);
        String command = commandRest[0];
        String result = "";

        switch (command) {
            case "show":
                result = show();
                break;
            case "add":
                result = add(commandRest[1]);
                break;
            case "check":
                result = updateTaskStatus(commandRest[1], true);
                break;
            case "uncheck":
                result = updateTaskStatus(commandRest[1], false);
                break;
            case "help":
                result = help();
                break;
            default:
                result = error(command);
                break;
        }
        return result;
    }

    private String updateTaskStatus(String idString, boolean done) {
        long id = Long.parseLong(idString);
        StringBuilder sb = new StringBuilder();
        boolean updated = done ? checkTaskUseCase.checkTask(id) : uncheckTaskUseCase.uncheckTask(id);

        if (!updated) {
            sb.append(String.format("Could not find a task with an ID of %d.%n", id));
        }
        return sb.toString();
    }

    private String show() {
        StringBuilder sb = new StringBuilder();

        for (ProjectDTO project : getProjectsUseCase.getProjects()) {
            sb.append(project.name).append(System.lineSeparator());
            for (TaskDTO task : project.tasks) {
                sb.append(String.format("    [%c] %d: %s%n", (task.done ? 'x' : ' '), task.id, task.description));
            }
            sb.append(System.lineSeparator());
        }
        return sb.toString();
    }

    private String add(String commandLine) {
        String[] subcommandRest = commandLine.split(" ", 2);
        String subcommand = subcommandRest[0];
        StringBuilder sb = new StringBuilder();

        if ("project".equals(subcommand)) {
            addProjectUseCase.addProject(subcommandRest[1]);
        } else if ("task".equals(subcommand)) {
            String[] projectTask = subcommandRest[1].split(" ", 2);
            String projectName = projectTask[0];
            String description = projectTask[1];

            if (!addTaskUseCase.addTask(projectName, description)) {
                sb.append(String.format("Could not find a project with the name \"%s\".", projectName));
                sb.append(System.lineSeparator());
            }
        }
        return sb.toString();
    }

    private String help() {
        StringBuilder sb = new StringBuilder();
        sb.append("Commands:\n");
        sb.append("  show\n");
        sb.append("  add project <project name>\n");
        sb.append("  add task <project name> <task description>\n");
        sb.append("  check <task ID>\n");
        sb.append("  uncheck <task ID>\n");
        sb.append("\n");
        return sb.toString();
    }

    private String error(String command) {
        return String.format("I don't know what the command \"%s\" is.%n", command);
    }
}
