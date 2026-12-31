package com.iker.emotia.services;

import com.iker.emotia.entities.Role;
import com.iker.emotia.entities.User;
import com.iker.emotia.repositories.AuthRespository;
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
 * Clase que prueba la funcionalidad del servicio de autenticacion del usuario
 * @author Iker
 */
@ExtendWith(MockitoExtension.class)
public class UserServiceTest {
    @Mock
    private AuthRespository authRespository;

    @InjectMocks
    private AuthService authService;

    @Test
    public void shouldReturnUsernameWhenUserExists() {
        User mockUser = new User("alice@gmail.com", "Alice", "Alice1224", Role.ROLE_USER,
                LocalDate.now(), true);

        when(authRespository.findByUsername(mockUser.getUsername()))
                .thenReturn(Optional.of(mockUser));

        assertEquals(
                "Alice",
                authService.loadUserByUsername(mockUser.getUsername())
                        .getUsername()
        );
    }
}

