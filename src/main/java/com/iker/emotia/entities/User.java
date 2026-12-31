package com.iker.emotia.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

/**
 * User entity
 */
@Entity
@Table(name = "users")
@Getter
@Setter
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_user;

    private String email;
    private String username;
    private String password;
    @Enumerated(EnumType.STRING)
    private Role role;
    private LocalDate account_created_at;
    private boolean is_active;

    @OneToMany(mappedBy = "user", fetch = FetchType.LAZY)
    private List<Conversation> conversations;

//    @OneToOne(fetch = FetchType.LAZY)
//    @MapsId
//    @JoinColumn(name = "id_message")
//    private Message message;

    public User() { }

    public User(String email, String username, String password, Role role, LocalDate account_created_at,
                boolean is_active) {
        this.email = email;
        this.username = username;
        this.password = password;
        this.role = role;
        this.account_created_at = account_created_at;
        this.is_active = is_active;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof User other)) return false;
        return id_user != null && id_user.equals(other.id_user);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}
