package com.example.taskmanager.model;

public class Task {
    private Long id;
    private String title;
    private String description;
    private Priority priority;
    private Status status;

    public Task(Long id, String title, String description, Priority priority, Status status) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.status = status;
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public Priority getPriority() { return priority; }
    public Status getStatus() { return status; }

    public void setId(Long id) { this.id = id; }
    public void setStatus(Status status) { this.status = status; }

    @Override
    public String toString() {
        return String.format("Task{id=%d, title='%s', priority=%s, status=%s}",
                id, title, priority, status);
    }

}
