package org.fola.data.models;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document
@Data
public class User {
    @Id
    private String id;
    private String name;
    private String phoneNumber;
    private String email;
    private String password;
    private LocalDateTime dateRegistered;
}
