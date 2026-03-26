package org.fola.utils;

import org.fola.data.models.Task;
import org.fola.data.models.User;
import org.fola.dtos.requests.CreateTaskRequest;
import org.fola.dtos.requests.SignUpRequest;
import org.fola.dtos.requests.UpdateTaskRequest;
import org.fola.dtos.responses.SignUpResponse;
import org.fola.dtos.responses.TaskResponse;
import org.fola.dtos.responses.UpdateTaskResponse;

import java.time.format.DateTimeFormatter;

public class Mapper {
    public static Task map(CreateTaskRequest request){
        Task task = new Task();
        task.setTitle(request.getTitle().trim());
        task.setDescription(request.getDescription().trim());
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
        response.setDueAt(task.getDueAt().format(formatter));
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

    public static User map(SignUpRequest request){
        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPhoneNumber(request.getPhoneNumber());
        user.setPassword(request.getPassword());
        user.setDateRegistered(request.getDateRegistered());
        return user;
    }

    public static SignUpResponse map(User user){
        SignUpResponse response = new SignUpResponse();
        response.setId(user.getId());
        response.setName(user.getName());
        response.setEmail(user.getEmail());
        response.setPhoneNumber(user.getPhoneNumber());
        response.setDateRegistered(user.getDateRegistered());
        return response;
    }
}
