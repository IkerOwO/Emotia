package com.iker.emotia.repositories;

import com.iker.therapyhiabackend.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface AuthRespository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);

    Optional<User> findByUsuario(String username);

    @Query("SELECT u.role FROM User u WHERE u.email = ?1")
    Optional<String> getRoleByEmail(String email);

    boolean existsByEmail(String email);
}
