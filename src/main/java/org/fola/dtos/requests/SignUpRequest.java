package org.fola.dtos.requests;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class SignUpRequest {
    private String name;
    private String phoneNumber;
    private String email;
    private String password;
    private LocalDateTime dateRegistered = LocalDateTime.now();
}
