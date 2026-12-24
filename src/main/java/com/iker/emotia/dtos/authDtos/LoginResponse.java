package com.iker.emotia.dtos.authDtos;

public record LoginResponse(
        String token,
        Long id,
        String username,
        String email,
        String role
) {}
