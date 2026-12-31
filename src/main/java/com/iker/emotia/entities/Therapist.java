package com.iker.emotia.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

/**
 * Therapist entity
 */
@Getter
@Setter
@Entity
@Table(name = "therapists")
public class Therapist {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_therapist;

    private String name;
    private String username;
    private String email;
    private String password;
    @Enumerated(EnumType.STRING)
    private Role role;
    private boolean is_account_active;
    private LocalDate account_created_at;

    @OneToMany(mappedBy = "therapist", fetch = FetchType.LAZY)
    private List<Conversation> conversations;

//    @OneToOne(fetch = FetchType.LAZY)
//    @MapsId
//    @JoinColumn(name = "id_message")
//    private Message message;

    public Therapist() { }

    public Therapist(String name, String username, String email, String password, Role role,
                     boolean is_account_active, LocalDate account_created_at) {
        this.name = name;
        this.username = username;
        this.email = email;
        this.password = password;
        this.role = role;
        this.is_account_active = is_account_active;
        this.account_created_at = account_created_at;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Therapist other)) return false;
        return id_therapist != null && id_therapist.equals(other.id_therapist);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}