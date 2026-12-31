package com.iker.emotia.repositories;

import com.iker.emotia.entities.Conversation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ConversationRepository extends JpaRepository<Conversation, Long> {
    @Query("SELECT c FROM Conversation c JOIN FETCH c.user WHERE c.user.id_user = ?1")
    List<Conversation> findAllByUserId(Long id);
}
