package org.fola.services;

import org.fola.data.models.Task;
import org.fola.data.repositories.TaskRepository;
import org.fola.dtos.requests.CreateTaskRequest;
import org.fola.dtos.responses.TaskResponse;
import org.fola.exceptions.TaskAlreadyExistsException;
import org.fola.utils.Mapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class TaskManager {
    @Autowired
    TaskRepository taskRepository;

    public TaskResponse createTask(CreateTaskRequest createTaskRequest){
        Task task = Mapper.map(createTaskRequest);
        checkTaskExists(task);
        taskRepository.save(task);
        return Mapper.map(task);
    }

    private void checkTaskExists(Task task) {
        if(taskRepository.existsByTitle(task.getTitle())) throw new TaskAlreadyExistsException("Task already exists!");
    }
}
