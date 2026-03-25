package services;

import org.fola.Main;
import org.fola.data.models.Task;
import org.fola.data.repositories.TaskRepository;
import org.fola.dtos.requests.CreateTaskRequest;
import org.fola.dtos.responses.TaskResponse;
import org.fola.exceptions.TaskAlreadyExistsException;
import org.fola.services.TaskManager;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(classes = Main.class)
public class ToDoServiceTest {
    @Autowired
    private TaskRepository taskRepository;
    @Autowired
    TaskManager taskManager;
    private CreateTaskRequest createTaskRequest;
    private TaskResponse taskResponse;

    @BeforeEach
    public void setUp(){
        createTaskRequest = new CreateTaskRequest();
        taskResponse = new TaskResponse();
        taskRepository.deleteAll();
    }

    @Test
    public void createNewTask_TaskIsNotCompleted(){
        createTaskRequest.setTitle("Learn Java");
        createTaskRequest.setDescription("OOP, Strings, Classes, Algorithm");
        createTaskRequest.setDueAt(LocalTime.of(16,0));
        taskResponse = taskManager.createTask(createTaskRequest);

        Optional<Task> task = taskRepository.findByTitle(taskResponse.getTitle());

        assertFalse(task.get().isCompleted());
        assertEquals("Learn Java", task.get().getTitle());
        assertEquals("16:00", String.valueOf(task.get().getDueAt()));
    }

    @Test
    public void createTwoTasksWithSameTitle_ExceptionIsThrown(){
        createTaskRequest.setTitle("Learn Java");
        createTaskRequest.setDescription("OOP, Strings, Classes, Algorithm");
        createTaskRequest.setDueAt(LocalTime.of(16,0));
        taskResponse = taskManager.createTask(createTaskRequest);

        Optional<Task> task = taskRepository.findByTitle(taskResponse.getTitle());
        assertFalse(task.get().isCompleted());

        CreateTaskRequest request = new CreateTaskRequest();
        request.setTitle("Learn Java");
        request.setDescription("Arrays, Iteration Techniques");
        request.setDueAt(LocalTime.of(22,0));
        assertThrows(TaskAlreadyExistsException.class, ()-> taskManager.createTask(request));
    }
}
