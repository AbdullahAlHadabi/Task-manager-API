package com.taskmanager.taskmanager.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.taskmanager.taskmanager.entity.Task;
import com.taskmanager.taskmanager.entity.TaskPriority;
import com.taskmanager.taskmanager.entity.TaskStatus;

public interface TaskRepository extends JpaRepository<Task, Long> {

    List<Task> findByUserId(Long userId);

    List<Task> findByUserIdAndStatus(Long userId, TaskStatus status);

    List<Task> findByUserIdAndPriority(Long userId, TaskPriority priority);

    List<Task> findByDueDateBefore(LocalDate date);

    long countByUserIdAndStatus(Long userId, TaskStatus status);
}
