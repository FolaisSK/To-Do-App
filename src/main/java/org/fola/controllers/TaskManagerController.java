package org.fola.controllers;

import org.fola.dtos.requests.CreateTaskRequest;
import org.fola.dtos.responses.ApiResponse;
import org.fola.services.TaskManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/to-do/manager")
public class TaskManagerController {
    @Autowired
    TaskManager taskManager;

    @PostMapping("/add-task")
    public ApiResponse createTask(@RequestBody CreateTaskRequest createTaskRequest){
        try {
            return new ApiResponse(true, HttpStatus.OK.name(), taskManager.createTask(createTaskRequest));
        } catch (Exception e) {
            return new ApiResponse(false, HttpStatus.BAD_REQUEST.name(), e.getMessage());
        }
    }

    @GetMapping("/view-task/{title}")
    public ApiResponse viewTask(@PathVariable("title") String title){
        try {
            return new ApiResponse(true, HttpStatus.OK.name(), taskManager.viewTask(title));
        } catch (Exception e) {
            return new ApiResponse(false, HttpStatus.BAD_REQUEST.name(), e.getMessage());
        }
    }

    @GetMapping("/view-all")
    public ApiResponse viewAllTasks(){
        try{
            return new ApiResponse(true, HttpStatus.OK.name(), taskManager.viewAllTasks());
        } catch (Exception e) {
            return new ApiResponse(false, HttpStatus.BAD_REQUEST.name(), e.getMessage());
        }
    }

}
