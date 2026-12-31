package com.iker.emotia.services;

import com.iker.emotia.entities.Conversation;
import com.iker.emotia.entities.Message;
import com.iker.emotia.entities.SenderType;
import com.iker.emotia.repositories.ConversationRepository;
import com.iker.emotia.repositories.MessageRepository;
import jakarta.transaction.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class MessageService {
    private final ConversationRepository conversationRepository;
    private final MessageRepository repository;

    public MessageService(ConversationRepository conversationRepository, MessageRepository repository) {
        this.conversationRepository = conversationRepository;
        this.repository = repository;
    }

    @Transactional
    public Message sendMessage(Long conversationId, String text, String username, SenderType senderType) {
        // Encontramos la conversacion mediante su ID
        Conversation conversation = conversationRepository.findById(conversationId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        // Si el SenderType es "USER" entonces conseguimos el usuario la entidad User,
        // si no lo es, lo conseguimos de la entidad Therapist
        String participant = senderType == SenderType.USER
                ? conversation.getUser().getUsername()
                : conversation.getTherapist().getUsername();

        if (!participant.equals(username)) {
            throw new AccessDeniedException("You aren't part of this conversation!");
        }
        // Construimos el nuevo mensaje
        Message message = new Message();
        message.setConversation(conversation);
        message.setSender(senderType);
        return repository.save(message);
    }

}
