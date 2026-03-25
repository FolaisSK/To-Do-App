package org.fola.data.models;

import lombok.Data;
import org.springframework.data.annotation.Id;

import java.time.LocalDateTime;

@Data
public class Task {
    @Id
    private String id;
    private String title;
    private String description;
    private boolean isCompleted;
    private LocalDateTime createdAt;
    private LocalDateTime dueAt;
}
