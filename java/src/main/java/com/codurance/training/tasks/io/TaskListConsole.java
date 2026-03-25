package com.codurance.training.tasks.io;

import com.codurance.training.tasks.adapters.TaskListAdapter;
import com.codurance.training.tasks.entities.TaskList;
import com.codurance.training.tasks.usecases.*;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;

public final class TaskListConsole implements Runnable {
    private static final String QUIT = "quit";

    private final BufferedReader in;
    private final PrintWriter out;
    private final TaskListAdapter taskListAdapter;

    public TaskListConsole(BufferedReader in, PrintWriter out, TaskListAdapter taskListAdapter) {
        this.in = in;
        this.out = out;
        this.taskListAdapter = taskListAdapter;
    }

    public static void main(String[] args) {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out = new PrintWriter(System.out);

        TaskList taskList = new TaskList();
        CheckTaskUseCase check = new CheckTaskUseCase(taskList);
        UncheckTaskUseCase uncheck = new UncheckTaskUseCase(taskList);
        AddTaskUseCase addTask = new AddTaskUseCase(taskList);
        AddProjectUseCase addProject = new AddProjectUseCase(taskList);
        GetProjectsUseCase getProjects = new GetProjectsUseCase(taskList);
        TaskListAdapter adapter = new TaskListAdapter(check, uncheck, addTask, addProject, getProjects);

        new TaskListConsole(in, out, adapter).run();
    }

    @Override
    public void run() {
        while (true) {
            out.print("> ");
            out.flush();

            String command;
            try {
                command = in.readLine();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            if (command == null || QUIT.equals(command)) {
                break;
            }
            String message = taskListAdapter.execute(command);
            out.print(message);
        }
    }
}
