package com.fitness.gateway.dto;

public record LoginRequest(
        String email,
        String password
) {}