package com.factory;

import com.factory.persistence.TaskRepository;

public class AppContextHolder {
    private static TaskRepository taskRepository;

    private AppContextHolder() {
    }

    public static void setTaskRepository(TaskRepository repo) {
        taskRepository = repo;
    }

    public static TaskRepository getTaskRepository() {
        return taskRepository;
    }
}
