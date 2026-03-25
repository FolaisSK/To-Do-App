package org.fola.dtos.responses;

import lombok.Data;

import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
public class TaskResponse {
    private String id;
    private String title;
    private String description;
    private boolean isCompleted;
    private LocalDateTime createdAt;
    private String dueAt;
}
