package com.taskmanager;

import com.taskmanager.dto.TaskDTO;
import com.taskmanager.model.Priority;
import com.taskmanager.model.TaskStatus;
import com.taskmanager.repository.TaskRepository;
import com.taskmanager.service.TaskService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class TaskServiceIntegrationTest {

    @Autowired
    private TaskService taskService;

    @Autowired
    private TaskRepository taskRepository;

    @BeforeEach
    void setUp() {
        taskRepository.deleteAll();
    }

    @Test
    void shouldCreateTask() {
        TaskDTO dto = TaskDTO.builder()
                .title("Tarea de prueba")
                .description("Descripción de prueba")
                .status(TaskStatus.PENDING)
                .priority(Priority.HIGH)
                .build();

        TaskDTO created = taskService.createTask(dto);

        assertThat(created.getId()).isNotNull();
        assertThat(created.getTitle()).isEqualTo("Tarea de prueba");
        assertThat(created.getStatus()).isEqualTo(TaskStatus.PENDING);
        assertThat(created.getPriority()).isEqualTo(Priority.HIGH);
    }

    @Test
    void shouldReturnAllTasks() {
        taskService.createTask(TaskDTO.builder().title("Task 1").build());
        taskService.createTask(TaskDTO.builder().title("Task 2").build());

        List<TaskDTO> tasks = taskService.getAllTasks();

        assertThat(tasks).hasSize(2);
    }

    @Test
    void shouldUpdateTaskStatus() {
        TaskDTO created = taskService.createTask(
                TaskDTO.builder().title("Tarea").priority(Priority.LOW).build()
        );

        TaskDTO updated = taskService.updateTaskStatus(created.getId(), TaskStatus.COMPLETED);

        assertThat(updated.getStatus()).isEqualTo(TaskStatus.COMPLETED);
    }

    @Test
    void shouldDeleteTask() {
        TaskDTO created = taskService.createTask(
                TaskDTO.builder().title("Para eliminar").build()
        );

        taskService.deleteTask(created.getId());

        assertThat(taskRepository.findById(created.getId())).isEmpty();
    }

    @Test
    void shouldSearchTasksByKeyword() {
        taskService.createTask(TaskDTO.builder().title("Implementar login").build());
        taskService.createTask(TaskDTO.builder().title("Diseñar UI").build());

        List<TaskDTO> results = taskService.searchTasks("login");

        assertThat(results).hasSize(1);
        assertThat(results.get(0).getTitle()).contains("login");
    }
}
