package org.fola.dtos.requests;

import lombok.Data;

import java.time.LocalTime;

@Data
public class UpdateTaskRequest {
    private String title;
    private String description;
    private LocalTime dueAt;
    private LocalTime updatedAt = LocalTime.now();
}
