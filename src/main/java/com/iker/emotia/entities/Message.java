package com.iker.emotia.entities;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;
import java.util.Objects;

/**
 * Message entity
 */
@Entity
@Table(name = "messages")
@Getter
@Setter
@Builder
public class Message {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_message;

    @Column(columnDefinition = "TEXT")
    private String text;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_conversation", nullable = false)
    private Conversation conversation;

    @Enumerated(EnumType.STRING)
    private SenderType sender;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private Instant sendAt;

    public Message() { }

    public Message(String text, SenderType sender) {
        this.text = text;
        this.sender = sender;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Message other)) return false;
        return id_message != null && id_message.equals(other.getId_message());
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}
