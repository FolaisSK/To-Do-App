package org.fola.dtos.requests;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;


import java.time.LocalTime;

@Data
public class CreateTaskRequest {
    private String title;
    private String description;
    @JsonFormat(pattern = "HH:mm")
    private LocalTime dueAt;
}
