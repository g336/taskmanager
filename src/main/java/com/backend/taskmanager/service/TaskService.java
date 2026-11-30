package com.backend.taskmanager.service;

import com.backend.taskmanager.dto.TaskRequestDTO;
import com.backend.taskmanager.dto.TaskResponseDTO;
import com.backend.taskmanager.model.Task;
import com.backend.taskmanager.model.TaskStatus;
import com.backend.taskmanager.repository.TaskRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public List<TaskResponseDTO> getAllTasks() {
        return taskRepository.findAll().stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @SuppressWarnings("null")
    public TaskResponseDTO createTask(TaskRequestDTO request) {
        Task task = new Task(
            null,
            request.getTitle(),
            request.getDescription(),
            request.getStatus() != null ? request.getStatus() : TaskStatus.PENDING,
            request.getDueDateTime(),
            false
        );
        Task savedTask = taskRepository.save(task);
        return mapToDTO(savedTask);
    }

    @SuppressWarnings("null")
    public TaskResponseDTO updateTaskStatus(Long id, TaskStatus status) {
        Task task = taskRepository.findById(id).orElseThrow(() -> new RuntimeException("Task not found"));
        task.setStatus(status);
        Task updatedTask = taskRepository.save(task);
        return mapToDTO(updatedTask);
    }

    @SuppressWarnings("null")
    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }

    @Scheduled(fixedRate = 60000)
    public void checkTaskTimers() {
        LocalDateTime now = LocalDateTime.now();
        List<Task> pendingTasks = taskRepository.findByStatusAndDueDateTimeBeforeAndNotifiedFalse(TaskStatus.PENDING, now);

        for (Task task : pendingTasks) {
            System.out.println("NOTIFICATION: Timer is up for task -> " + task.getTitle() + " (Due: " + task.getDueDateTime() + ")");
            task.setNotified(true);
            taskRepository.save(task);
        }
    }

    private TaskResponseDTO mapToDTO(Task task) {
        return new TaskResponseDTO(
            task.getId(),
            task.getTitle(),
            task.getDescription(),
            task.getStatus(),
            task.getDueDateTime(),
            task.isNotified()
        );
    }
}