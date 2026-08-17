package com.drive.project.Model;

import jakarta.persistence.Entity;
import lombok.Data;

@Data
@Entity
public class User {
    private String username;
    private String name;
    private String password;
}
