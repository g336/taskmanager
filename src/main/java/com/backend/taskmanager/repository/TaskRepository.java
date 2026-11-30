package com.backend.taskmanager.repository;

import com.backend.taskmanager.model.Task;
import com.backend.taskmanager.model.TaskStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByStatusAndDueDateTimeBeforeAndNotifiedFalse(TaskStatus status, LocalDateTime time);
}