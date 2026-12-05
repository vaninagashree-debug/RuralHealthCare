package com.ruralhealthcare.dto;

import lombok.Data;
import java.util.Set;

@Data
public class SignupRequest {
    private String username;
    private String password;
    private String name;
    private String role; // ADMIN, DOCTOR, RECEPTIONIST
}
