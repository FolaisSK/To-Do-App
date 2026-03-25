package org.fola.services;

import org.fola.data.models.Task;
import org.fola.data.repositories.TaskRepository;
import org.fola.dtos.requests.CreateTaskRequest;
import org.fola.dtos.requests.UpdateTaskRequest;
import org.fola.dtos.responses.TaskResponse;
import org.fola.dtos.responses.UpdateTaskResponse;
import org.fola.exceptions.TaskAlreadyExistsException;
import org.fola.exceptions.TaskDoesNotExistException;
import org.fola.exceptions.TaskTitleIsBlankException;
import org.fola.utils.Mapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
public class TaskManager {
    @Autowired
    TaskRepository taskRepository;

    public TaskResponse createTask(CreateTaskRequest createTaskRequest){
        //if(createTaskRequest.getTitle().trim().isEmpty()) throw new TaskTitleIsBlankException("Title is blank!");
        Task task = Mapper.map(createTaskRequest);
        task.setTitle(createTaskRequest.getTitle());
        System.out.println(createTaskRequest);
        System.out.println(task);
        //checkTaskExists(task);
        taskRepository.save(task);
        TaskResponse taskResponse = Mapper.map(task);
        System.out.println(taskResponse);
        return taskResponse;
    }

    public UpdateTaskResponse updateTask(UpdateTaskRequest updateTaskRequest){
        Optional<Task> foundTask = taskRepository.findByTitle(updateTaskRequest.getTitle().trim());
        if(foundTask.isEmpty()) throw new TaskDoesNotExistException("Task Does Not Exist!");
        foundTask.get().setDescription(updateTaskRequest.getDescription().trim());
        foundTask.get().setDueAt(updateTaskRequest.getDueAt());
        taskRepository.save(foundTask.get());
        return Mapper.map(updateTaskRequest);
    }

    public String deleteTask(String title){
        Optional<Task> task =  taskRepository.findByTitle(title.trim());
        if (task.isEmpty()) throw new TaskDoesNotExistException("Task Does Not Exist!");
        taskRepository.delete(task.get());
        return "Task Successfully Deleted!";
    }

    public TaskResponse markAsCompleted(String title){
        if(title.isBlank()) throw new TaskTitleIsBlankException("Title is blank!");
        Task task = taskRepository.findByTitle(title.trim()).orElseThrow(()-> new TaskDoesNotExistException("Task does Not Exist!"));
        task.setCompleted(true);
        taskRepository.save(task);
        return Mapper.map(task);
    }

    public TaskResponse viewTask(String title){
        Optional<Task> task =  taskRepository.findByTitle(title.trim());
        if(task.isEmpty()) throw new TaskDoesNotExistException("Task Does Not Exist!");
        return Mapper.map(task.get());
    }

    public List<TaskResponse> viewAllTasks(){
        return taskRepository.findAll().stream().map(task -> Mapper.map(task)).toList();
    }

    private void checkTaskExists(Task task) {
        if(taskRepository.existsByTitle(task.getTitle())) throw new TaskAlreadyExistsException("Task already exists!");
    }
}
