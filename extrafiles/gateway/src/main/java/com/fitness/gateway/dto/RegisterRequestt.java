package com.fitness.gateway.dto;

import lombok.Data;

@Data
public class RegisterRequestt {
    private String email;
    private String password;
    private String firstName;
    private String lastName;
}
