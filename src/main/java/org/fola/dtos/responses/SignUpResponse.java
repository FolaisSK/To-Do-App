package org.fola.dtos.responses;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class SignUpResponse {
    private String id;
    private String name;
    private String phoneNumber;
    private String email;
    private LocalDateTime dateRegistered;
}
