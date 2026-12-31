package com.iker.emotia.dtos.messageDtos;

import com.iker.emotia.entities.SenderType;

import java.time.Instant;

public record MessageResponse(
        Long id,
        String text,
        SenderType sender,
        Instant sendAt
) { }
