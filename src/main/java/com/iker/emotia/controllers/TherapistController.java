package com.iker.emotia.controllers;

import com.iker.emotia.dtos.authDtos.LoginRequest;
import com.iker.emotia.dtos.authDtos.LoginResponse;
import com.iker.emotia.dtos.authDtos.RegisterTherapistRequest;
import com.iker.emotia.services.TherapistService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * REST Controller para el login / registro del terapeuta
 */
@RestController
@RequestMapping("/therapist")
@CrossOrigin(origins = "*")
public class TherapistController {
    private final TherapistService service;

    public TherapistController(TherapistService service) {
        this.service = service;
    }

    @PostMapping("/register")
    public ResponseEntity<?> createUser(@Valid @RequestBody RegisterTherapistRequest request) {
        service.createTherapistUser(request);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> loginTherapist(@Valid @RequestBody LoginRequest request) {
        return ResponseEntity.ok(service.loginTherapist(request));
    }

    @PutMapping("/{id}/cuentaActiva")
    public ResponseEntity<?> updateAccountActiva(@Valid @RequestBody boolean cuentaActiva, @PathVariable Long id) {
        service.updateAccountActive(id, cuentaActiva);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteAccount(@PathVariable Long id) {
        service.deleteAccount(id);
        return ResponseEntity.status(HttpStatus.OK).build();
    }
}
