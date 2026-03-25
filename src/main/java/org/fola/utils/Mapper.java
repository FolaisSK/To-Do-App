package org.fola.utils;

import org.fola.data.models.Task;
import org.fola.dtos.requests.CreateTaskRequest;
import org.fola.dtos.responses.TaskResponse;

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
        response.setId(response.getId());
        response.setCompleted(task.isCompleted());
        response.setCreatedAt(task.getCreatedAt());
        response.setDueAt(String.valueOf(task.getDueAt()));
        return response;
    }
}
