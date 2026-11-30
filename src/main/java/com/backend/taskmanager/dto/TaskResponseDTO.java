package com.backend.taskmanager.dto;

import com.backend.taskmanager.model.TaskStatus;
import java.time.LocalDateTime;

public class TaskResponseDTO {
    private Long id;
    private String title;
    private String description;
    private TaskStatus status;
    private LocalDateTime dueDateTime;
    private boolean notified;

    public TaskResponseDTO(Long id, String title, String description, TaskStatus status, LocalDateTime dueDateTime, boolean notified) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.status = status;
        this.dueDateTime = dueDateTime;
        this.notified = notified;
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public TaskStatus getStatus() { return status; }
    public LocalDateTime getDueDateTime() { return dueDateTime; }
    public boolean isNotified() { return notified; }
}