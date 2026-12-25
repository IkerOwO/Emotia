package com.iker.emotia.repositories;

import com.iker.emotia.entities.Therapist;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface TherapistRepository extends JpaRepository<Therapist, Long> {
    @Query("SELECT t.name FROM Therapist t WHERE t.email = ?1")
    Optional<Therapist> getNameByEmail(String name);

    Optional<Therapist> findByEmail(String email);

    Optional<Therapist> findByUsername(String username);

    @Query("SELECT t.role FROM Therapist t WHERE t.email = ?1")
    Optional<String> getRoleByEmail(String email);

    boolean existsByEmail(String email);

    Therapist getById(Long id);

    @Query("SELECT t.email FROM Therapist t WHERE t.id_therapist = ?1")
    Optional<Therapist> getEmailById(Long id);

}
