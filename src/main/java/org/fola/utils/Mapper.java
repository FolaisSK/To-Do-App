package org.fola.utils;

import org.fola.data.models.Task;
import org.fola.dtos.requests.CreateTaskRequest;
import org.fola.dtos.requests.UpdateTaskRequest;
import org.fola.dtos.responses.TaskResponse;
import org.fola.dtos.responses.UpdateTaskResponse;

import java.time.format.DateTimeFormatter;

public class Mapper {
    public static Task map(CreateTaskRequest request){
        Task task = new Task();
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setDueAt(request.getDueAt());
        return task;
    }

    public static TaskResponse map(Task task){
        TaskResponse response = new TaskResponse();
        response.setTitle(task.getTitle());
        response.setDescription(task.getDescription());
        response.setId(task.getId());
        response.setCompleted(task.isCompleted());
        response.setCreatedAt(task.getCreatedAt());
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");
        response.setDueAt(task.getDueAt() != null ? task.getDueAt().format(formatter) : null);
        return response;
    }

    public static UpdateTaskResponse map(UpdateTaskRequest request){
        UpdateTaskResponse response = new UpdateTaskResponse();
        response.setTitle(request.getTitle().trim());
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");
        response.setUpdatedAt(request.getUpdatedAt().format(formatter));
        response.setDueAt(request.getDueAt().format(formatter));
        return response;
    }
}
