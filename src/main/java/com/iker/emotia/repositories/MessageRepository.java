package com.iker.emotia.repositories;

import com.iker.emotia.entities.Message;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface MessageRepository extends JpaRepository<Message, Long> {
    @Query("""
        SELECT m FROM Message m
        JOIN FETCH m.conversation
        WHERE m.conversation.id_conversation = ?1
        ORDER BY m.sendAt, m.id_message
        """)
    List<Message> findHistory(Long id);
}
