package com.iker.emotia.services;

import com.iker.emotia.entities.Role;
import com.iker.emotia.entities.Therapist;
import com.iker.emotia.repositories.TherapistRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

/**
 * Clase que prueba la funcionalidad del servicio de autenticacion del terapeuta
 */
@ExtendWith(MockitoExtension.class)
public class TherapistServiceTest {
    @Mock
    private TherapistRepository repository;

    @InjectMocks
    private TherapistService service;

    @Test
    public void shouldReturnEmailWhenUserExists() {
        Therapist mockTherapist = new Therapist("Alice", "Alice_therapist", "alice@gmail.com",
                "alice12354", Role.ROLE_THERAPIST, true, LocalDate.now());
        mockTherapist.setId_therapist(1L);

        when(repository.findById(1L))
                .thenReturn(Optional.of(mockTherapist));

        assertEquals(
                "alice@gmail.com",
                service.getTherapistEmailById(1L)
        );
    }
}
