package services;

import org.fola.Main;
import org.fola.data.models.Task;
import org.fola.data.repositories.TaskRepository;
import org.fola.dtos.requests.CreateTaskRequest;
import org.fola.dtos.requests.UpdateTaskRequest;
import org.fola.dtos.responses.TaskResponse;
import org.fola.dtos.responses.UpdateTaskResponse;
import org.fola.exceptions.TaskAlreadyExistsException;
import org.fola.exceptions.TaskDoesNotExistException;
import org.fola.exceptions.TaskTitleIsBlankException;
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
    private UpdateTaskRequest updateTaskRequest;
    private UpdateTaskResponse updateTaskResponse;

    @BeforeEach
    public void setUp(){
        createTaskRequest = new CreateTaskRequest();
        taskResponse = new TaskResponse();
        updateTaskRequest = new UpdateTaskRequest();
        updateTaskResponse = new UpdateTaskResponse();
        taskRepository.deleteAll();
    }

    @Test
    public void createNewTask_TaskIsNotCompleted(){
        createTaskRequest.setTitle("Learn Java");
        createTaskRequest.setDescription("OOP, Strings, Classes, Algorithm");
        createTaskRequest.setDueAt(LocalTime.of(16,0));
        taskResponse = taskManager.createTask(createTaskRequest);

        Optional<Task> task = taskRepository.findByTitle(taskResponse.getTitle());
        assertTrue(task.isPresent());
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

    @Test
    public void createTaskWithBlankName_ThrowsException(){
        createTaskRequest.setTitle(" ");
        createTaskRequest.setDescription("OOP, Strings, Classes, Algorithm");
        createTaskRequest.setDueAt(LocalTime.of(16,0));
        assertThrows(TaskTitleIsBlankException.class, ()->taskManager.createTask(createTaskRequest));
    }

    @Test
    public void createTask_UpdateTaskTitleAndDescription_TaskIsNotCompleted(){
        createTaskRequest.setTitle("Learn Java");
        createTaskRequest.setDescription("OOP, Strings, Classes, Algorithm");
        createTaskRequest.setDueAt(LocalTime.of(16,0));
        taskResponse = taskManager.createTask(createTaskRequest);
        Optional<Task> task = taskRepository.findByTitle(taskResponse.getTitle());

        assertTrue(task.isPresent());
        assertFalse(task.get().isCompleted());
        assertEquals("Learn Java", task.get().getTitle());
        assertEquals("16:00", String.valueOf(task.get().getDueAt()));

        updateTaskRequest.setTitle("Learn Java");
        updateTaskRequest.setDescription("Lambdas, Functions");
        updateTaskRequest.setDueAt(LocalTime.of(21,0));
        updateTaskResponse = taskManager.updateTask(updateTaskRequest);

        task = taskRepository.findByTitle(updateTaskResponse.getTitle());
        assertTrue(task.isPresent());
        assertFalse(task.get().isCompleted());
        assertEquals("Learn Java", task.get().getTitle());
        assertEquals("21:00", String.valueOf(task.get().getDueAt()));
    }

    @Test
    public void createTwoTasks_DeleteFirstTask_DeletedTaskTitleCannotBeFound(){
        createTaskRequest.setTitle("Learn JavaScript");
        createTaskRequest.setDescription("OOP, Strings, Classes, Algorithm");
        createTaskRequest.setDueAt(LocalTime.of(16,0));
        taskResponse = taskManager.createTask(createTaskRequest);

        Optional<Task> task = taskRepository.findByTitle(taskResponse.getTitle());
        assertTrue(task.isPresent());
        assertFalse(task.get().isCompleted());

        CreateTaskRequest request = new CreateTaskRequest();
        request.setTitle("Learn Java");
        request.setDescription("Arrays, Iteration Techniques");
        request.setDueAt(LocalTime.of(22,0));
        TaskResponse response = taskManager.createTask(request);

        Optional<Task> taskTwo = taskRepository.findByTitle(response.getTitle());
        assertTrue(taskTwo.isPresent());
        assertFalse(taskTwo.get().isCompleted());

        taskManager.deleteTask(task.get().getTitle());
        Optional<Task> deletedTask = taskRepository.findByTitle("Learn JavaScript");
        assertTrue(deletedTask.isEmpty());
    }

    @Test
    public void deleteTaskThatDoesNotExist_ExceptionIsThrown(){
        assertThrows(TaskDoesNotExistException.class, ()-> taskManager.deleteTask("Buy Groceries12345"));
    }

    @Test
    public void createNewTask_MarkAsCompleted_TaskIsCompleted(){
        createTaskRequest.setTitle("Go To The Gym");
        createTaskRequest.setDescription("Leg Day, 5KM run");
        createTaskRequest.setDueAt(LocalTime.of(18,0));
        taskResponse = taskManager.createTask(createTaskRequest);

        Optional<Task> task = taskRepository.findByTitle(taskResponse.getTitle());
        assertTrue(task.isPresent());
        assertFalse(task.get().isCompleted());

        taskManager.markAsCompleted(task.get().getTitle());
        Optional<Task> foundTask = taskRepository.findByTitle(taskResponse.getTitle());
        assertTrue(foundTask.isPresent());
        assertTrue(foundTask.get().isCompleted());
    }

    @Test
    public void markWrongTaskAsCompleted_ExceptionIsThrown(){
        assertThrows(TaskDoesNotExistException.class, ()-> taskManager.markAsCompleted("Buy Groceries1234"));
    }
}
