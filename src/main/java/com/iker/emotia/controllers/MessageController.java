package com.iker.emotia.controllers;

import com.iker.emotia.dtos.messageDtos.MessageRequest;
import com.iker.emotia.dtos.messageDtos.MessageResponse;
import com.iker.emotia.entities.Message;
import com.iker.emotia.entities.SenderType;
import com.iker.emotia.services.MessageService;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

/**
 * REST Controller que se encarga de lo relacionado con las conversaciones y los mensajes
 */
@RestController
@RequestMapping("/conversation")
public class MessageController {
    private final MessageService service;

    public MessageController(MessageService service) {
        this.service = service;
    }

    /**
     * Metodo que introduce un mensaje en la conversacion indicada
     * @param id
     * @param request
     * @param auth
     * @return
     */
    @PostMapping("/{id}/messages")
    public MessageResponse sendMessage(@PathVariable Long id, @Valid @RequestBody MessageRequest request,
                                       Authentication auth) {
        // Vemos si el usuario que manda el mensaje tiene el role de "therapist" o "user"
        boolean isTherapist = auth.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_THERAPIST"));

        // Mandamos el mensaje al servicio indicando si el booleano da verdadero que es terapeuta
        // y si es falso es un usuario normal
        Message m = service.sendMessage(id, request.text(), auth.getName(),
                isTherapist ? SenderType.THERAPIST : SenderType.USER);
        return new MessageResponse(m.getId_message(), m.getText(), m.getSender(), m.getSendAt());
    }
}
