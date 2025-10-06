package s2i.dev.todolist.controller;

import s2i.dev.todolist.dto.TaskRequest;
import s2i.dev.todolist.dto.TaskResponse;
import s2i.dev.todolist.service.TaskService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.time.LocalDateTime;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class TaskControllerSimpleTest {

    private MockMvc mockMvc;

    @Mock
    private TaskService taskService;

    @InjectMocks
    private TaskController taskController;

    private ObjectMapper objectMapper;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(taskController).build();
        objectMapper = new ObjectMapper();
        // Для корректной работы с Java 17 records
        objectMapper.findAndRegisterModules();
    }

    @Test
    void createTask_ShouldReturnCreatedTask() throws Exception {
        // Given
        TaskRequest request = new TaskRequest("Test Task", "Test Description", false);
        TaskResponse response = new TaskResponse(1L, "Test Task", "Test Description",
                false, LocalDateTime.now(), null);

        when(taskService.createTask(any(TaskRequest.class))).thenReturn(response);

        // When & Then
        mockMvc.perform(post("/api/tasks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.title").value("Test Task"))
                .andExpect(jsonPath("$.description").value("Test Description"))
                .andExpect(jsonPath("$.completed").value(false));
    }

    @Test
    void getAllTasks_ShouldReturnTasksList() throws Exception {
        // Given
        TaskResponse task1 = new TaskResponse(1L, "Task 1", "Description 1",
                false, LocalDateTime.now(), null);
        TaskResponse task2 = new TaskResponse(2L, "Task 2", "Description 2",
                true, LocalDateTime.now(), LocalDateTime.now());

        when(taskService.getAllTasks()).thenReturn(List.of(task1, task2));

        // When & Then
        mockMvc.perform(get("/api/tasks"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].id").value(1L))
                .andExpect(jsonPath("$[1].id").value(2L));
    }

    @Test
    void getTaskById_ShouldReturnTask() throws Exception {
        // Given
        TaskResponse response = new TaskResponse(1L, "Test Task", "Test Description",
                false, LocalDateTime.now(), null);

        when(taskService.getTaskById(1L)).thenReturn(response);

        // When & Then
        mockMvc.perform(get("/api/tasks/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.title").value("Test Task"));
    }

    @Test
    void updateTask_ShouldReturnUpdatedTask() throws Exception {
        // Given
        TaskRequest request = new TaskRequest("Updated Task", "Updated Description", true);
        TaskResponse response = new TaskResponse(1L, "Updated Task", "Updated Description",
                true, LocalDateTime.now(), LocalDateTime.now());

        when(taskService.updateTask(anyLong(), any(TaskRequest.class))).thenReturn(response);

        // When & Then
        mockMvc.perform(put("/api/tasks/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Updated Task"))
                .andExpect(jsonPath("$.completed").value(true));
    }

    @Test
    void deleteTask_ShouldReturnNoContent() throws Exception {
        // When & Then
        mockMvc.perform(delete("/api/tasks/1"))
                .andExpect(status().isNoContent());

        verify(taskService, times(1)).deleteTask(1L);
    }

    @Test
    void createTask_WithInvalidData_ShouldReturnBadRequest() throws Exception {
        // Given
        TaskRequest invalidRequest = new TaskRequest("", "", null); // Empty title

        // When & Then
        mockMvc.perform(post("/api/tasks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(invalidRequest)))
                .andExpect(status().isBadRequest());
    }
}