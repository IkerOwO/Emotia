package com.iker.emotia.dtos.messageDtos;

import jakarta.validation.constraints.NotBlank;

public record MessageRequest(
        @NotBlank
        String text
) { }
