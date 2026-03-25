package org.fola.dtos.requests;

import lombok.Data;

import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
public class CreateTaskRequest {
    private String title;
    private String description;
    private LocalTime dueAt;
}
