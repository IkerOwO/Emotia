package com.iker.emotia.repositories;

import com.iker.emotia.entities.Therapist;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface TherapistRepository extends JpaRepository<Therapist, Long> {
    @Query("SELECT t.name FROM Therapist t WHERE t.email = ?1")
    Optional<Therapist> getNameByEmail(String name);
}
