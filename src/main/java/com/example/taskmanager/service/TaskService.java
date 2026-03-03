package com.example.taskmanager.service;

import com.example.taskmanager.model.Task;
import com.example.taskmanager.model.Priority;
import java.util.List;

public interface TaskService {
    Task createTask(String title, String description, Priority priority);
    List<Task> getAllTasks();
    void updateTaskStatus(Long id, com.example.taskmanager.model.Status status);
    void showStats();
}