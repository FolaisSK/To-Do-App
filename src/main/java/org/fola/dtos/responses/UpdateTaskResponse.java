package org.fola.dtos.responses;

import lombok.Data;

@Data
public class UpdateTaskResponse {
    private String title;
    private String updatedAt;
    private String dueAt;
}
