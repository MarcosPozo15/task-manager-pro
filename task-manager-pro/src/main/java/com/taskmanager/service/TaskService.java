package com.taskmanager.service;

import com.taskmanager.dto.TaskDTO;
import com.taskmanager.model.Priority;
import com.taskmanager.model.TaskStatus;

import java.util.List;

public interface TaskService {

    List<TaskDTO> getAllTasks();

    TaskDTO getTaskById(Long id);

    TaskDTO createTask(TaskDTO taskDTO);

    TaskDTO updateTask(Long id, TaskDTO taskDTO);

    void deleteTask(Long id);

    List<TaskDTO> getTasksByStatus(TaskStatus status);

    List<TaskDTO> getTasksByPriority(Priority priority);

    List<TaskDTO> getTasksByCategory(Long categoryId);

    List<TaskDTO> searchTasks(String keyword);

    TaskDTO updateTaskStatus(Long id, TaskStatus status);
}
