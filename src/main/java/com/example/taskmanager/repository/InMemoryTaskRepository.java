package com.example.taskmanager.repository;

import com.example.taskmanager.model.Task;
import com.example.taskmanager.model.Status;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

@Component
@Primary
@Profile("dev")
public class InMemoryTaskRepository implements TaskRepository {
    private final List<Task> tasks = new ArrayList<>();
    private final AtomicInteger counter = new AtomicInteger();

    public Task save(Task task) {
        task.setId((long) counter.getAndIncrement());
        tasks.add(task);
        return task;
    }

    public List<Task> findAll() {
        return tasks.stream()
                .map(task -> new Task(task.getId(), task.getTitle(), task.getDescription(), task.getPriority(), task.getStatus()))
                .collect(Collectors.toList());
    }

    public void delete(Long id) {
         tasks.stream()
                .filter(t -> t.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Задача с id " + id + " не найдена"));
    }

    @Override
    public void updateStatus(Long id, Status status) {
        Task task = tasks.stream()
                .filter(t -> t.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Задача с id " + id + " не найдена"));

        task.setStatus(status);
    }
}